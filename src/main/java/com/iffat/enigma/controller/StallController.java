package com.iffat.enigma.controller;

import com.iffat.enigma.dto.ApiResponse;
import com.iffat.enigma.dto.StallRequest;
import com.iffat.enigma.dto.StallResponse;
import com.iffat.enigma.service.MerchantService;
import com.iffat.enigma.service.StallService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/merchants/{merchantId}/stalls")
@RequiredArgsConstructor
public class StallController {

	private final StallService stallService;
	private final MerchantService merchantService;

	@PostMapping
	public ResponseEntity<ApiResponse<StallResponse>> createStallByMerchantId(@PathVariable(name = "merchantId") String merchantId, @RequestBody StallRequest request) {
		StallResponse stallResponse = stallService.createStallByMerchantId(merchantId, request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<StallResponse>builder()
						.data(stallResponse)
						.build());
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<StallResponse>>> getAllStallByMerchant(@PathVariable String merchantId) {
		List<StallResponse> stallResponses = stallService.getAllStall(merchantId);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<StallResponse>>builder()
						.data(stallResponses)
						.build());
	}
}
