package com.iffat.enigma.controller;

import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.dto.request.StallRequest;
import com.iffat.enigma.dto.response.PagingResponse;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.service.StallService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/stalls")
@RequiredArgsConstructor
public class StallController {

	private final StallService stallService;

	@PostMapping
	public ResponseEntity<ApiResponse<StallResponse>> createStall(@Valid @RequestBody StallRequest request) {
		StallResponse stallResponse = stallService.createByMerchantId(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<StallResponse>builder()
						.data(stallResponse)
						.build());
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<StallResponse>>> getAllStall(@RequestParam(value = "page", required = false, defaultValue = "0") int page,
																		@RequestParam(value = "size", required = false, defaultValue = "10") int size) {
		Page<StallResponse> pageStall = stallService.getAllStall(page, size);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<StallResponse>>builder()
						.data(pageStall.getContent())
						.paging(PagingResponse.builder()
								.count(pageStall.getContent().size())
								.totalPage(pageStall.getTotalPages())
								.page(pageStall.getNumber())
								.size(pageStall.getSize())
								.build())
						.build());
	}
}
