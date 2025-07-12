package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.*;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.PaymentRepository;
import com.iffat.enigma.service.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportServiceImpl implements ReportService {

	private final MerchantService merchantService;
	private final StallService stallService;
	private final StorageTransactionService storageTransactionService;
	private final StorageLocationService storageLocationService;
	private final PaymentRepository paymentRepository;

	@Override
	public List<StorageTransactionResponse> getStorageAndPaymentByMerchant(String merchantId) {
		// Get Merchant By ID
		MerchantResponse merchantDto = merchantService.getMerchantById(merchantId);
		Merchant merchant = EntityDtoMapper.toEntity(merchantDto);

		// Get Stall By Merchant
		List<StallResponse> stallDto = stallService.getStallByMerchant(merchant);
		List<String> stallIds = stallDto.stream()
				.map(EntityDtoMapper::toEntity)
				.toList()
				.stream().map(Stall::getId)
				.toList();
		// Get Transaction By Stall Ids
		return storageTransactionService.getTransactionByStallIds(stallIds);
	}

	@Override
	public List<MonthlyRevenueResponse> getMonthlyRevenue(String year) {
		List<Object[]> monthlyRevenues = paymentRepository.getMonthlyRevenue(year);
		List<MonthlyRevenueResponse> monthlyRevenueResponses = new ArrayList<>();
		monthlyRevenues.forEach(req -> {
			String month = (String) req[0];
			BigDecimal totalRevenue = (BigDecimal) req[1];
			monthlyRevenueResponses.add(MonthlyRevenueResponse.builder()
					.month(month)
					.totalRevenue(totalRevenue)
					.build());
		});
		return monthlyRevenueResponses;
	}

	@Override
	public ActiveStallCountResponse activeStallCountByPaid(Status status) {
		Long activeStall = storageTransactionService.getActiveStallByStatus(status);
		return ActiveStallCountResponse.builder()
				.activeStallCount(activeStall)
				.build();
	}

	@Override
	public LocationCapacityResponse getAvailableCapacityByLocation(String storageLocationId) {
		StorageLocationResponse locationDto = storageLocationService.getStorageLocationById(storageLocationId);
		Long availableCapacity = storageTransactionService.getAvailableCapacity(locationDto.getId());
		return LocationCapacityResponse.builder()
				.locationId(locationDto.getId())
				.locationName(locationDto.getName())
				.totalCapacity(locationDto.getCapacity())
				.occupied(locationDto.getCapacity() - availableCapacity.intValue())
				.available(availableCapacity.intValue())
				.build();
	}
}
