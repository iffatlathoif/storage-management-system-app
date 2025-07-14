package com.iffat.enigma.controller;

import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.StorageTransactionResponse;
import com.iffat.enigma.service.StorageTransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/storage-transactions")
public class StorageTransactionController {

	private final StorageTransactionService storageTransactionService;

	@PostMapping
	public ResponseEntity<ApiResponse<StorageTransactionResponse>> createPaymentForStorageTransaction(@Valid @RequestBody StorageTransactionRequest request) {
		StorageTransactionResponse storageTransactionResponse = storageTransactionService.createPaymentForStorageTransaction(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<StorageTransactionResponse>builder()
						.data(storageTransactionResponse)
						.build());
	}
}
