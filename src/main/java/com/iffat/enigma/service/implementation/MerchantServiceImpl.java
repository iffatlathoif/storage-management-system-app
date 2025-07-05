package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.MerchantRepository;
import com.iffat.enigma.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class MerchantServiceImpl implements MerchantService {

	private final MerchantRepository merchantRepository;

	@Override
	public MerchantResponse create(MerchantRequest merchantRequest) {
		Merchant merchant = EntityDtoMapper.toEntity(merchantRequest);
		merchant.setCreatedAt(LocalDateTime.now());
		Merchant savedMerchant = merchantRepository.save(merchant);
		return EntityDtoMapper.toDto(savedMerchant);
	}
}
