package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.dto.StallRequest;
import com.iffat.enigma.dto.StallResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.StallRepository;
import com.iffat.enigma.service.MerchantService;
import com.iffat.enigma.service.StallService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StallServiceImpl implements StallService {

	private final StallRepository stallRepository;
	private final MerchantService merchantService;

	@Override
	public StallResponse createStallByMerchantId(String merchantId, StallRequest stallRequest) {

		MerchantResponse merchantResponse = merchantService.getMerchantById(merchantId);
		Merchant merchant = EntityDtoMapper.toEntity(merchantResponse);

		Stall stall = EntityDtoMapper.toEntity(stallRequest, merchant);
		stall.setCreatedAt(LocalDateTime.now());
		Stall savedStall = stallRepository.save(stall);

		return EntityDtoMapper.toDto(savedStall);
	}

	@Override
	public StallResponse getStallById(String stallId) {
		Stall stall = stallRepository.findById(stallId)
				.orElseThrow(() -> new ApiNotFoundException(stallId, "id", "Stall"));
		return EntityDtoMapper.toDto(stall);
	}
}
