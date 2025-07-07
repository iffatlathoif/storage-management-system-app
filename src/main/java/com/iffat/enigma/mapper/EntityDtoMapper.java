package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.*;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import com.iffat.enigma.entity.StorageLocation;

public class EntityDtoMapper {
	// Merchant
	public static Merchant toEntity(MerchantRequest merchantRequest) {
		return Merchant.builder()
				.name(merchantRequest.getName())
				.phone(merchantRequest.getPhone())
				.build();
	}

	public static Merchant toEntity(MerchantResponse merchantResponse) {
		return Merchant.builder()
				.id(merchantResponse.getId())
				.name(merchantResponse.getName())
				.phone(merchantResponse.getPhone())
				.createdAt(merchantResponse.getCreatedAt())
				.build();
	}

	public static MerchantResponse toDto(Merchant merchant) {
		return MerchantResponse.builder()
				.id(merchant.getId())
				.name(merchant.getName())
				.phone(merchant.getPhone())
				.createdAt(merchant.getCreatedAt())
				.build();
	}

	// Stall
	public static Stall toEntity(StallRequest stallRequest, Merchant merchant) {
		return Stall.builder()
				.name(stallRequest.getName())
				.size(stallRequest.getSize())
				.merchant(merchant)
				.build();
	}

	public static StallResponse toDto(Stall stall) {
		return StallResponse.builder()
				.id(stall.getId())
				.name(stall.getName())
				.size(stall.getSize())
				.createdAt(stall.getCreatedAt())
				.build();
	}

	// Storage Location
	public static StorageLocation toEntity(StorageLocationRequest request) {
		return StorageLocation.builder()
				.name(request.getName())
				.capacity(request.getCapacity())
				.openTime(request.getOpenTime())
				.closeTime(request.getCloseTime())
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
