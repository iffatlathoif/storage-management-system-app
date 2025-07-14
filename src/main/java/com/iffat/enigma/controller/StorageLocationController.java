package com.iffat.enigma.controller;

import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.dto.request.StorageLocationRequest;
import com.iffat.enigma.dto.response.StorageLocationResponse;
import com.iffat.enigma.service.StorageLocationService;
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
@RequestMapping("/api/v1/storage-locations")
public class StorageLocationController {
	private final StorageLocationService storageLocationService;

	@PostMapping
	public ResponseEntity<ApiResponse<StorageLocationResponse>> createStorageLocation(@Valid @RequestBody StorageLocationRequest request) {
		StorageLocationResponse storageLocationResponse = storageLocationService.createStorageLocation(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<StorageLocationResponse>builder()
						.data(storageLocationResponse)
						.build());
	}
}
