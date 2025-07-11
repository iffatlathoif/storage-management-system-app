package com.iffat.enigma.service;

import com.iffat.enigma.dto.MonthlyRevenueResponse;
import com.iffat.enigma.dto.StorageTransactionResponse;

import java.util.List;

public interface ReportService {
	List<StorageTransactionResponse> getStorageAndPaymentByMerchant(String merchantId);
	List<MonthlyRevenueResponse> getMonthlyRevenue(String year);
}
