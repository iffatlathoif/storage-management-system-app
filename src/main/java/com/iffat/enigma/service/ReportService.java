package com.iffat.enigma.service;

import com.iffat.enigma.dto.response.ActiveStallCountResponse;
import com.iffat.enigma.dto.response.LocationCapacityResponse;
import com.iffat.enigma.dto.response.MonthlyRevenueResponse;
import com.iffat.enigma.dto.response.StorageTransactionResponse;
import com.iffat.enigma.enumeration.Status;

import java.util.List;

public interface ReportService {
	List<StorageTransactionResponse> getStorageAndPaymentByMerchant(String merchantId);
	List<MonthlyRevenueResponse> getMonthlyRevenue(String year);
	ActiveStallCountResponse activeStallCountByPaid(Status status);
	LocationCapacityResponse getAvailableCapacityByLocation(String storageLocationId);
}
