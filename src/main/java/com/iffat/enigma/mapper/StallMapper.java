package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.request.StallRequest;
import com.iffat.enigma.dto.response.MerchantResponse;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;

import java.util.List;

public class StallMapper {
	// Stall
	public static Stall toEntity(StallRequest stallRequest, Merchant merchant) {
		return Stall.builder()
				.name(stallRequest.getName())
				.size(stallRequest.getSize())
				.merchant(merchant)
				.build();
	}

	public static Stall toEntity(StallResponse stallResponse) {
		Merchant merchant = MerchantMapper.toEntity(stallResponse.getMerchantResponse());
		return Stall.builder()
				.id(stallResponse.getId())
				.name(stallResponse.getName())
				.size(stallResponse.getSize())
				.createdAt(stallResponse.getCreatedAt())
				.merchant(merchant)
				.build();
	}

	public static StallResponse toDto(Stall stall) {
		MerchantResponse merchantResponse = MerchantMapper.toDto(stall.getMerchant());
		return StallResponse.builder()
				.id(stall.getId())
				.name(stall.getName())
				.size(stall.getSize())
				.createdAt(stall.getCreatedAt())
				.merchantResponse(merchantResponse)
				.build();
	}

	public static List<StallResponse> toDtoList(List<Stall> stalls) {
		return stalls.stream()
				.map(StallMapper::toDto)
				.toList();
	}
}
