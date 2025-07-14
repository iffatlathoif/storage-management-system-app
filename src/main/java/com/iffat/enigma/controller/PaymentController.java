package com.iffat.enigma.controller;

import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.dto.request.PaymentRequest;
import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

	private final PaymentService paymentService;

	@PutMapping("/storage-transaction/{id}/pay")
	public ResponseEntity<ApiResponse<PaymentResponse>> completePayment(@PathVariable("id") String storageTransactionId, @RequestBody PaymentRequest request) {
		PaymentResponse paymentResponse = paymentService.completePayment(storageTransactionId, request);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<PaymentResponse>builder()
						.data(paymentResponse)
						.build());
	}
}
