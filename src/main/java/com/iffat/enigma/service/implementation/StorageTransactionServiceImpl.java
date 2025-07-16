package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.dto.response.StorageLocationResponse;
import com.iffat.enigma.dto.response.StorageTransactionResponse;
import com.iffat.enigma.entity.Payment;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.exception.MinimumOneMonthPeriodException;
import com.iffat.enigma.exception.StallAlreadyStoredException;
import com.iffat.enigma.mapper.StorageTransactionMapper;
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
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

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
	public StorageTransactionResponse createPaymentForStorageTransaction(StorageTransactionRequest request) {
		StallResponse stallResponse = stallService.getStallById(request.getStallId());
		StorageLocationResponse storageLocationResponse = storageLocationService.getStorageLocationById(request.getStorageLocationId());

		Optional<StorageTransaction> storageTransactionDB = storageTransactionRepository.findByStallIdAndActive(stallResponse.getId());
		if (storageTransactionDB.isPresent()) {
			throw new StallAlreadyStoredException();
		}

		StorageTransaction storageTransaction = StorageTransactionMapper.toEntity(request, stallResponse, storageLocationResponse);
		LocalDate startDate = storageTransaction.getStartDate();
		LocalDate endDate = storageTransaction.getEndDate();
		if (!isValidRangeDate(startDate, endDate)) {
			throw new MinimumOneMonthPeriodException();
		}

		String price = stallResponse.getSize().getPrice();
		int months = Period.between(startDate, endDate).getMonths();
		BigDecimal monthlyPrice = new BigDecimal(price);
		BigDecimal totalPrice = new BigDecimal(months).multiply(monthlyPrice);

		storageTransaction.setMonthlyPrice(monthlyPrice);
		storageTransaction.setTotalPrice(totalPrice);
		storageTransaction.setCreatedAt(LocalDateTime.now());
		storageTransaction.setStatus(Status.PENDING);
		StorageTransaction savedStorageTransaction = storageTransactionRepository.save(storageTransaction);

		PaymentResponse paymentDto = savePaymentPending(savedStorageTransaction);
		return StorageTransactionMapper.toDto(savedStorageTransaction, stallResponse, storageLocationResponse, paymentDto);
	}

	@Override
	public StorageTransactionResponse getTransactionById(String transactionId) {
		StorageTransaction transaction = storageTransactionRepository.findById(transactionId).orElseThrow(() -> new ApiNotFoundException("Storage Transaction","id" , transactionId));
		return StorageTransactionMapper.toDto(transaction);
	}

	@Override
	public List<StorageTransactionResponse> getTransactionByStallIds(List<String> stallIds) {
		List<StorageTransaction> storageTransactions = storageTransactionRepository.findAllByStallIdIn(stallIds);
		return storageTransactions.stream()
				.map(StorageTransactionMapper::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public Long getActiveStallByStatus(Status status) {
		return storageTransactionRepository.findActiveStall(status);
	}

	@Override
	public Long getAvailableCapacity(String storageLocationId) {
		return storageTransactionRepository.countLocationCapacityAvailable(storageLocationId);
	}

	private PaymentResponse savePaymentPending(StorageTransaction savedStorageTransaction) {
		Payment payment = Payment.builder()
				.amount(savedStorageTransaction.getTotalPrice())
				.paymentDate(LocalDateTime.now())
				.status(Status.PENDING)
				.createdAt(LocalDateTime.now())
				.storageTransaction(savedStorageTransaction)
				.build();
		return paymentService.createPayment(payment);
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
