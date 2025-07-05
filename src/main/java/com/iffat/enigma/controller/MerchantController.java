package com.iffat.enigma.controller;

import com.iffat.enigma.dto.ApiResponse;
import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchants")
public class MerchantController {

	private final MerchantService merchantService;

	@PostMapping
	public ResponseEntity<ApiResponse<MerchantResponse>> createMerchant(@Valid @RequestBody MerchantRequest request) {
		MerchantResponse merchantResponse = merchantService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<MerchantResponse>builder()
						.data(merchantResponse)
						.build());
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<MerchantResponse>>> getAllMerchant() {
		List<MerchantResponse> merchantResponses = merchantService.getAllMerchants();
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<MerchantResponse>>builder()
						.data(merchantResponses)
						.build());
	}

	@GetMapping("{id}")
	public ResponseEntity<ApiResponse<MerchantResponse>> getMerchantById(@PathVariable("id") String id) {
		MerchantResponse merchantResponse = merchantService.getMerchantById(id);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<MerchantResponse>builder()
						.data(merchantResponse)
						.build());
	}
}
