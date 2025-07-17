package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.ActiveStallCountResponse;
import com.iffat.enigma.dto.response.LocationCapacityResponse;
import com.iffat.enigma.dto.response.StorageTransactionResponse;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;

import java.util.List;

public interface StorageTransactionService {
	// dto
	StorageTransactionResponse createPaymentForStorageTransaction(StorageTransactionRequest request);
	List<StorageTransactionResponse> getTransactionByStallIds(List<String> stallIds);
	List<StorageTransactionResponse> getStorageAndPaymentByMerchant(String merchantId);
	LocationCapacityResponse getAvailableCapacityByLocation(String storageLocationId);
	ActiveStallCountResponse activeStallCountByPaid(Status status);
	//entity
	StorageTransaction getEntityById(String id);
}
