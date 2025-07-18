package com.iffat.enigma.controller;

import com.iffat.enigma.dto.request.PaymentRequest;
import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.*;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.service.PaymentService;
import com.iffat.enigma.service.StorageTransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/storage-transactions")
public class StorageTransactionController {

	private final StorageTransactionService storageTransactionService;
	private final PaymentService paymentService;

	@PostMapping
	public ResponseEntity<ApiResponse<StorageTransactionResponse>> createPaymentForStorageTransaction(@Valid @RequestBody StorageTransactionRequest request) {
		StorageTransactionResponse storageTransactionResponse = storageTransactionService.createPaymentForStorageTransaction(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<StorageTransactionResponse>builder()
						.data(storageTransactionResponse)
						.build());
	}

	@PutMapping("{id}/pay")
	public ResponseEntity<ApiResponse<PaymentResponse>> completePayment(@PathVariable("id") String storageTransactionId, @Valid @RequestBody PaymentRequest request) {
		PaymentResponse paymentResponse = paymentService.completePayment(storageTransactionId, request);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<PaymentResponse>builder()
						.data(paymentResponse)
						.build());
	}

	@GetMapping("/storage-history")
	public ResponseEntity<ApiResponse<List<StorageTransactionResponse>>> getStorageAndPaymentByMerchant(@RequestParam String merchantId) {
		List<StorageTransactionResponse> storageTransactionResponses = storageTransactionService.getStorageAndPaymentByMerchant(merchantId);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<StorageTransactionResponse>>builder()
						.data(storageTransactionResponses)
						.build());
	}

	@GetMapping("/storage-locations/{id}/capacity")
	public ResponseEntity<ApiResponse<LocationCapacityResponse>> getCapacityAvailable(@PathVariable String id) {
		LocationCapacityResponse availableCapacityByLocationDto = storageTransactionService.getAvailableCapacityByLocation(id);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<LocationCapacityResponse>builder()
						.data(availableCapacityByLocationDto)
						.build());
	}

	@GetMapping("/active-stalls")
	public ResponseEntity<ApiResponse<ActiveStallCountResponse>> getActiveStall() {
		ActiveStallCountResponse activeStallDto = storageTransactionService.activeStallCountByPaid(Status.PAID);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<ActiveStallCountResponse>builder()
						.data(activeStallDto)
						.build());
	}
}
