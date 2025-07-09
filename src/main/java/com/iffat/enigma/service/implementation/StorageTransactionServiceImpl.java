package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.*;
import com.iffat.enigma.entity.Payment;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.exception.MinimumOneMonthPeriodException;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.StorageTransactionRepository;
import com.iffat.enigma.service.PaymentService;
import com.iffat.enigma.service.StallService;
import com.iffat.enigma.service.StorageLocationService;
import com.iffat.enigma.service.StorageTransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StorageTransactionServiceImpl implements StorageTransactionService {

	private final StorageTransactionRepository storageTransactionRepository;
	private final StallService stallService;
	private final StorageLocationService storageLocationService;
	private final PaymentService paymentService;

	@Transactional
	@Override
	public StorageTransactionResponse createTransaction(StorageTransactionRequest request) {
		List<StorageTransaction> storageTransactions = new ArrayList<>();
		request.getStorageTransactions().forEach(requestDto -> {
			StallResponse stallResponse = stallService.getStallById(requestDto.getStallId());
			StorageLocationResponse storageLocationResponse = storageLocationService.getStorageLocationById(requestDto.getStorageLocationId());

			StorageTransaction storageTransaction = EntityDtoMapper.toEntity(requestDto, stallResponse, storageLocationResponse);
			if (!isValidRangeDate(storageTransaction.getStartDate(), storageTransaction.getEndDate())) {
				throw new MinimumOneMonthPeriodException();
			}

			String price = stallResponse.getSize().getPrice();
			int months = Period.between(storageTransaction.getStartDate(), storageTransaction.getEndDate()).getMonths();
			BigDecimal monthlyPrice = new BigDecimal(price);
			BigDecimal totalPrice = new BigDecimal(months).multiply(monthlyPrice);

			storageTransaction.setMonthlyPrice(monthlyPrice);
			storageTransaction.setTotalPrice(totalPrice);
			storageTransaction.setCreatedAt(LocalDateTime.now());
			storageTransactions.add(storageTransaction);
		});

		List<StorageTransaction> savedStorageTransactions = storageTransactionRepository.saveAll(storageTransactions);
		BigDecimal totalPrice = calculateTotalPrice(savedStorageTransactions);
		String id = savedStorageTransactions.stream().map(StorageTransaction::getId).findFirst().get();

		// set payment setelah save storage transaction
		Payment payment = Payment.builder()
				.amount(totalPrice)
				.paymentDate(LocalDateTime.now())
				.status(Status.PENDING)
				.paymentMethod(request.getPaymentMethod())
				.createdAt(LocalDateTime.now())
				.storageTransaction(StorageTransaction.builder().id(id).build())
				.build();
		PaymentResponse paymentResponse = paymentService.createPayment(payment);
//		return EntityDtoMapper.toDto(savedStorageTransactions, stallResponse, storageLocationResponse);
		return null;
	}

	private static BigDecimal calculateTotalPrice(List<StorageTransaction> savedStorageTransactions) {
		BigDecimal totalPrice = BigDecimal.ZERO;
		for (StorageTransaction savedStorageTransaction : savedStorageTransactions) {
			totalPrice = totalPrice.add(savedStorageTransaction.getTotalPrice());
		}
		return totalPrice;
	}

	/**
	 * menentukan jangka waktu nya minimal 1 bulan
	 * @param startDate
	 * @param endDate
	 * @return jika 1 bulan mengembalikan true jika tidak false
	 */
	private boolean isValidRangeDate(LocalDate startDate, LocalDate endDate) {
		return !endDate.isBefore(startDate.plusMonths(1));
	}
}
