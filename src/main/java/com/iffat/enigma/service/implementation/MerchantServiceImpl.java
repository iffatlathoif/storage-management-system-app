package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.request.MerchantRequest;
import com.iffat.enigma.dto.response.MerchantResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.MerchantRepository;
import com.iffat.enigma.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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
	public Page<MerchantResponse> getAllMerchants(int pageNum, int pageSize) {
		Pageable pageable = PageRequest.of(pageNum, pageSize);
		Page<Merchant> merchants = merchantRepository.findAll(pageable);
		List<MerchantResponse> merchantDtos = merchants.getContent().stream()
				.map(EntityDtoMapper::toDto)
				.collect(Collectors.toList());
		return new PageImpl<>(merchantDtos, pageable, merchants.getTotalElements());
	}

	@Override
	public MerchantResponse getMerchantById(String id) {
		Merchant merchant = merchantRepository.findById(id)
				.orElseThrow(() -> new ApiNotFoundException(id, "id", "Merchant"));
		return EntityDtoMapper.toDto(merchant);
	}
}
