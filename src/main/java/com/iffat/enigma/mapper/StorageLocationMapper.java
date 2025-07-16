package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.request.StorageLocationRequest;
import com.iffat.enigma.dto.response.StorageLocationResponse;
import com.iffat.enigma.entity.StorageLocation;

public class StorageLocationMapper {
	// Storage Location
	public static StorageLocation toEntity(StorageLocationRequest request) {
		return StorageLocation.builder()
				.name(request.getName())
				.capacity(request.getCapacity())
				.openTime(request.getOpenTime())
				.closeTime(request.getCloseTime())
				.build();
	}

	public static StorageLocation toEntity(StorageLocationResponse response) {
		return StorageLocation.builder()
				.id(response.getId())
				.name(response.getName())
				.capacity(response.getCapacity())
				.openTime(response.getOpenTime())
				.closeTime(response.getCloseTime())
				.createdAt(response.getCreatedAt())
				.build();
	}

	public static StorageLocationResponse toDto(StorageLocation storageLocation) {
		return StorageLocationResponse.builder()
				.id(storageLocation.getId())
				.name(storageLocation.getName())
				.capacity(storageLocation.getCapacity())
				.openTime(storageLocation.getOpenTime())
				.closeTime(storageLocation.getCloseTime())
				.createdAt(storageLocation.getCreatedAt())
				.build();
	}
}
