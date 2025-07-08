package com.iffat.enigma.service.implementation;

import com.iffat.enigma.constants.Constants;
import com.iffat.enigma.dto.StallResponse;
import com.iffat.enigma.dto.StorageLocationResponse;
import com.iffat.enigma.dto.StorageTransactionRequest;
import com.iffat.enigma.dto.StorageTransactionResponse;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Size;
import com.iffat.enigma.exception.MinimumOneMonthPeriodException;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.StorageTransactionRepository;
import com.iffat.enigma.service.StallService;
import com.iffat.enigma.service.StorageLocationService;
import com.iffat.enigma.service.StorageTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

@Service
@RequiredArgsConstructor
public class StorageTransactionServiceImpl implements StorageTransactionService {

	private final StorageTransactionRepository storageTransactionRepository;
	private final StallService stallService;
	private final StorageLocationService storageLocationService;

	@Override
	public StorageTransactionResponse createTransaction(StorageTransactionRequest request) {
		StallResponse stallResponse = stallService.getStallById(request.getStallId());
		StorageLocationResponse storageLocationResponse = storageLocationService.getStorageLocationById(request.getStorageLocationId());

		StorageTransaction storageTransaction = EntityDtoMapper.toEntity(request, stallResponse, storageLocationResponse);
		if (!isValidRangeDate(storageTransaction.getStartDate(), storageTransaction.getEndDate())) {
			throw new MinimumOneMonthPeriodException();
		}

		String price = stallResponse.getSize().equals(Size.SMALL) ? Constants.SMALL_PRICE : Constants.LARGE_PRICE;
		int months = Period.between(storageTransaction.getStartDate(), storageTransaction.getEndDate()).getMonths();
		BigDecimal monthlyPrice = new BigDecimal(price);
		BigDecimal totalPrice = new BigDecimal(months).multiply(monthlyPrice);

		storageTransaction.setMonthlyPrice(monthlyPrice);
		storageTransaction.setTotalPrice(totalPrice);
		storageTransaction.setCreatedAt(LocalDateTime.now());

		StorageTransaction savedStorageTransactions = storageTransactionRepository.save(storageTransaction);
		return EntityDtoMapper.toDto(savedStorageTransactions, stallResponse, storageLocationResponse);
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
