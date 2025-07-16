package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.StorageTransactionResponse;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;

import java.util.List;

public interface StorageTransactionService {
	// dto
	StorageTransactionResponse createPaymentForStorageTransaction(StorageTransactionRequest request);
	StorageTransactionResponse getTransactionById(String transactionId);
	List<StorageTransactionResponse> getTransactionByStallIds(List<String> stallIds);
	Long getActiveStallByStatus(Status status);
	Long getAvailableCapacity(String storageLocationId);
	//entity
	StorageTransaction getEntityById(String id);
}
