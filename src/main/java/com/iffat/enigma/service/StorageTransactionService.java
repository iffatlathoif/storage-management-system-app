package com.iffat.enigma.service;

import com.iffat.enigma.dto.StorageTransactionRequest;
import com.iffat.enigma.dto.StorageTransactionResponse;

public interface StorageTransactionService {
	StorageTransactionResponse createPaymentForStorageTransaction(StorageTransactionRequest request);
	StorageTransactionResponse getTransactionById(String transactionId);
}
