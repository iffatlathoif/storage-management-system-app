package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.request.MerchantRequest;
import com.iffat.enigma.dto.response.MerchantResponse;
import com.iffat.enigma.entity.Merchant;

import java.util.List;

public class MerchantMapper {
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

	public static List<MerchantResponse> toDtoList(List<Merchant> merchants) {
		return merchants.stream()
				.map(MerchantMapper::toDto)
				.toList();
	}
}
