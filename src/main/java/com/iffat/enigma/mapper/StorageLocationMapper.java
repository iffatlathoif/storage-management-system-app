package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.request.StorageLocationRequest;
import com.iffat.enigma.dto.response.StorageLocationResponse;
import com.iffat.enigma.entity.StorageLocation;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class StorageLocationMapper {
	private static DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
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
				.openTime(LocalTime.parse(response.getOpenTime()))
				.closeTime(LocalTime.parse(response.getCloseTime()))
				.createdAt(response.getCreatedAt())
				.build();
	}

	public static StorageLocationResponse toDto(StorageLocation storageLocation) {
		return StorageLocationResponse.builder()
				.id(storageLocation.getId())
				.name(storageLocation.getName())
				.capacity(storageLocation.getCapacity())
				.openTime(timeFormatter.format(storageLocation.getOpenTime()))
				.closeTime(timeFormatter.format(storageLocation.getCloseTime()))
				.createdAt(storageLocation.getCreatedAt())
				.build();
	}
}
