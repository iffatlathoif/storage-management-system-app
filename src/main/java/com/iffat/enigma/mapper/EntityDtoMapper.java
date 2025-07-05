package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.entity.Merchant;

public class EntityDtoMapper {

	public static Merchant toEntity(MerchantRequest merchantRequest) {
		return Merchant.builder()
				.name(merchantRequest.getName())
				.phone(merchantRequest.getPhone())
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
}
