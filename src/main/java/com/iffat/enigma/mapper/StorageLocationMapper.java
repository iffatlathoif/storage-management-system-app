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

	public static StorageLocation toEntity(StorageLocationResponse StorageLocationResponse) {
		return StorageLocation.builder()
				.id(StorageLocationResponse.getId())
				.name(StorageLocationResponse.getName())
				.capacity(StorageLocationResponse.getCapacity())
				.openTime(StorageLocationResponse.getOpenTime())
				.closeTime(StorageLocationResponse.getCloseTime())
				.createdAt(StorageLocationResponse.getCreatedAt())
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
