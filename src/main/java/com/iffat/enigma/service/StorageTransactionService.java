package com.iffat.enigma.service;

import com.iffat.enigma.dto.StorageTransactionRequest;
import com.iffat.enigma.dto.StorageTransactionResponse;

public interface StorageTransactionService {
	StorageTransactionResponse createTransaction(StorageTransactionRequest request);
}
