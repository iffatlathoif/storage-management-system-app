package com.iffat.enigma.controller;

import com.iffat.enigma.dto.request.MerchantRequest;
import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.dto.response.MerchantResponse;
import com.iffat.enigma.dto.response.PagingResponse;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.service.MerchantService;
import com.iffat.enigma.service.StallService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/merchants")
public class MerchantController {

	private final MerchantService merchantService;
	private final StallService stallService;

	@PostMapping
	public ResponseEntity<ApiResponse<MerchantResponse>> createMerchant(@Valid @RequestBody MerchantRequest request) {
		MerchantResponse merchantResponse = merchantService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<MerchantResponse>builder()
						.data(merchantResponse)
						.build());
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<MerchantResponse>>> getAllMerchant(
			@RequestParam(value = "page", required = false, defaultValue = "0") int page,
			@RequestParam(value = "size", required = false, defaultValue = "10") int size) {
		Page<MerchantResponse> merchantPage = merchantService.getAllMerchants(page, size);

		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<MerchantResponse>>builder()
						.data(merchantPage.getContent())
						.paging(PagingResponse.builder()
								.count(merchantPage.getContent().size())
								.totalPage(merchantPage.getTotalPages())
								.page(merchantPage.getNumber())
								.size(merchantPage.getSize())
								.build())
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

	@GetMapping("{merchantId}/stalls")
	public ResponseEntity<ApiResponse<List<StallResponse>>> getAllStallByMerchant(@PathVariable String merchantId) {
		List<StallResponse> stallResponses = stallService.getAllStall(merchantId);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<StallResponse>>builder()
						.data(stallResponses)
						.build());
	}
}
