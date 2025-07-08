package com.iffat.enigma.service;

import com.iffat.enigma.dto.StorageLocationRequest;
import com.iffat.enigma.dto.StorageLocationResponse;

public interface StorageLocationService {
	StorageLocationResponse createStorageLocation(StorageLocationRequest request);
	StorageLocationResponse getStorageLocationById(String storageLocationId);
}
