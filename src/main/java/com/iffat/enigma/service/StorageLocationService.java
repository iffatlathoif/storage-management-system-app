package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.StorageLocationRequest;
import com.iffat.enigma.dto.response.StorageLocationResponse;

public interface StorageLocationService {
	StorageLocationResponse createStorageLocation(StorageLocationRequest request);
	StorageLocationResponse getStorageLocationById(String storageLocationId);
}
