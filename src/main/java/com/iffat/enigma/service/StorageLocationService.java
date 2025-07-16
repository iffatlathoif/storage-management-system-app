package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.StorageLocationRequest;
import com.iffat.enigma.dto.response.StorageLocationResponse;
import com.iffat.enigma.entity.StorageLocation;

public interface StorageLocationService {
	// dto
	StorageLocationResponse createStorageLocation(StorageLocationRequest request);
	StorageLocationResponse getStorageLocationById(String storageLocationId);
	// entity
	StorageLocation getEntityById(String id);
}
