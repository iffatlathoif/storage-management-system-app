package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.MerchantRepository;
import com.iffat.enigma.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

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

	@Override
	public List<MerchantResponse> getAllMerchants() {
		List<Merchant> merchants = merchantRepository.findAll();
		return merchants.stream()
				.map(EntityDtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public MerchantResponse getMerchantById(String id) {
		Merchant merchant = merchantRepository.findById(id)
				.orElseThrow(() -> new ApiNotFoundException(id, "id", "Merchant"));
		return EntityDtoMapper.toDto(merchant);
	}
}
