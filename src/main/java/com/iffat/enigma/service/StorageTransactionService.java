package com.iffat.enigma.service;

import com.iffat.enigma.dto.StorageTransactionRequest;
import com.iffat.enigma.dto.StorageTransactionResponse;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;

import java.util.List;

public interface StorageTransactionService {
	StorageTransactionResponse createPaymentForStorageTransaction(StorageTransactionRequest request);
	StorageTransactionResponse getTransactionById(String transactionId);
	List<StorageTransactionResponse> getTransactionByStallIds(List<String> stallIds);
	Long getActiveStallByStatus(Status status);
	Long getAvailableCapacity(String storageLocationId);
}
