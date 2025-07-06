package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.dto.StallRequest;
import com.iffat.enigma.dto.StallResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;

public class EntityDtoMapper {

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
}
