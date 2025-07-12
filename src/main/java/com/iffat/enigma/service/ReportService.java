package com.iffat.enigma.service;

import com.iffat.enigma.dto.ActiveStallCountResponse;
import com.iffat.enigma.dto.LocationCapacityResponse;
import com.iffat.enigma.dto.MonthlyRevenueResponse;
import com.iffat.enigma.dto.StorageTransactionResponse;
import com.iffat.enigma.enumeration.Status;

import java.util.List;

public interface ReportService {
	List<StorageTransactionResponse> getStorageAndPaymentByMerchant(String merchantId);
	List<MonthlyRevenueResponse> getMonthlyRevenue(String year);
	ActiveStallCountResponse activeStallCountByPaid(Status status);
	LocationCapacityResponse getAvailableCapacityByLocation(String storageLocationId);
}
