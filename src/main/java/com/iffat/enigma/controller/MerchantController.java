package com.iffat.enigma.controller;

import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.service.MerchantService;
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
@RequestMapping("/api/v1/merchants")
public class MerchantController {

	private final MerchantService merchantService;

	@PostMapping
	public ResponseEntity<MerchantResponse> createMerchant(@Valid @RequestBody MerchantRequest request) {
		MerchantResponse merchantResponse = merchantService.create(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(merchantResponse);
	}
}
