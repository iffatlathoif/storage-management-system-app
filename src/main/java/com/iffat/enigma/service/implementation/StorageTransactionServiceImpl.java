package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.*;
import com.iffat.enigma.entity.*;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.exception.MinimumOneMonthPeriodException;
import com.iffat.enigma.exception.StallAlreadyStoredException;
import com.iffat.enigma.exception.StorageLocationCapacityExceededException;
import com.iffat.enigma.mapper.StallMapper;
import com.iffat.enigma.mapper.StorageTransactionMapper;
import com.iffat.enigma.repository.StorageTransactionRepository;
import com.iffat.enigma.service.*;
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
	private final MerchantService merchantService;
	private final StallService stallService;
	private final StorageLocationService storageLocationService;
	private final PaymentService paymentService;

	@Transactional
	@Override
	public StorageTransactionResponse createPaymentForStorageTransaction(StorageTransactionRequest request) {
		Stall stall = stallService.getEntityById(request.getStallId());
		StorageLocation storageLocation = storageLocationService.getEntityById(request.getStorageLocationId());

		StorageTransaction storageTransaction = StorageTransactionMapper.toEntity(request, stall, storageLocation);
		LocalDate startDate = storageTransaction.getStartDate();
		LocalDate endDate = storageTransaction.getEndDate();
		if (!isValidRangeDate(startDate, endDate)) {
			throw new MinimumOneMonthPeriodException();
		}

		storageTransactionRepository.findByStallIdAndActive(stall.getId())
				.ifPresent(t -> { throw new StallAlreadyStoredException(); });

		LocationCapacityResponse availableCapacityByLocation = getAvailableCapacityByLocation(storageLocation.getId());
		if (availableCapacityByLocation.getAvailable() <= 0) {
			throw new StorageLocationCapacityExceededException();
		}

		String price = stall.getSize().getPrice();
		int months = Period.between(startDate, endDate).getMonths();
		BigDecimal monthlyPrice = new BigDecimal(price);
		BigDecimal totalPrice = new BigDecimal(months).multiply(monthlyPrice);

		storageTransaction.setMonthlyPrice(monthlyPrice);
		storageTransaction.setTotalPrice(totalPrice);
		storageTransaction.setCreatedAt(LocalDateTime.now());
		storageTransaction.setStatus(Status.PENDING);
		StorageTransaction savedStorageTransaction = storageTransactionRepository.save(storageTransaction);

		PaymentResponse paymentDto = savePaymentPending(savedStorageTransaction);
		return StorageTransactionMapper.toDto(savedStorageTransaction, stall, storageLocation, paymentDto);
	}

	@Override
	public List<StorageTransactionResponse> getTransactionByStallIds(List<String> stallIds) {
		List<StorageTransaction> storageTransactions = storageTransactionRepository.findAllByStallIdIn(stallIds);
		return storageTransactions.stream()
				.map(StorageTransactionMapper::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public List<StorageTransactionResponse> getStorageAndPaymentByMerchant(String merchantId) {
		Merchant merchant = merchantService.getEntityById(merchantId);

		List<StallResponse> stallDto = stallService.getStallByMerchant(merchant);
		List<String> stallIds = stallDto.stream()
				.map(StallMapper::toEntity)
				.toList()
				.stream().map(Stall::getId)
				.toList();

		return getTransactionByStallIds(stallIds);
	}

	@Override
	public LocationCapacityResponse getAvailableCapacityByLocation(String storageLocationId) {
		StorageLocation storageLocation = storageLocationService.getEntityById(storageLocationId);
		Long availableCapacity = storageTransactionRepository.countLocationCapacityAvailable(storageLocation.getId());
		return LocationCapacityResponse.builder()
				.locationId(storageLocation.getId())
				.locationName(storageLocation.getName())
				.totalCapacity(storageLocation.getCapacity())
				.occupied(availableCapacity.intValue())
				.available(storageLocation.getCapacity() - availableCapacity.intValue())
				.build();
	}

	@Override
	public ActiveStallCountResponse activeStallCountByPaid(Status status) {
		Long activeStall = storageTransactionRepository.findActiveStall(status);
		return ActiveStallCountResponse.builder()
				.activeStallCount(activeStall)
				.build();
	}

	@Override
	public StorageTransaction getEntityById(String id) {
		return storageTransactionRepository.findById(id)
				.orElseThrow(() -> new ApiNotFoundException(id, "id", "Storage Transaction"));
	}

	private PaymentResponse savePaymentPending(StorageTransaction savedStorageTransaction) {
		LocalDateTime now = LocalDateTime.now();
		Payment payment = Payment.builder()
				.amount(savedStorageTransaction.getTotalPrice())
				.paymentDate(now)
				.status(Status.PENDING)
				.createdAt(now)
				.storageTransaction(savedStorageTransaction)
				.build();
		return paymentService.createPayment(payment);
	}

	/**
	 * menentukan jangka waktu nya minimal 1 bulan
	 *
	 * @param startDate
	 * @param endDate
	 * @return jika 1 bulan mengembalikan true jika tidak false
	 */
	private boolean isValidRangeDate(LocalDate startDate, LocalDate endDate) {
		return !endDate.isBefore(startDate.plusMonths(1));
	}
}
