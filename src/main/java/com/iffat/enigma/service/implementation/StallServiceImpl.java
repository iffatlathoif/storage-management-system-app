package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.response.MerchantResponse;
import com.iffat.enigma.dto.request.StallRequest;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.StallRepository;
import com.iffat.enigma.service.MerchantService;
import com.iffat.enigma.service.StallService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Slf4j
public class StallServiceImpl implements StallService {

	private final StallRepository stallRepository;
	private final MerchantService merchantService;

	@Override
	public StallResponse createStallByMerchantId(StallRequest request) {

		MerchantResponse merchantResponse = merchantService.getMerchantById(request.getMerchantId());
		Merchant merchant = EntityDtoMapper.toEntity(merchantResponse);

		Stall stall = EntityDtoMapper.toEntity(request, merchant);
		stall.setCreatedAt(LocalDateTime.now());
		Stall savedStall = stallRepository.save(stall);

		return EntityDtoMapper.toDto(savedStall);
	}

	@Override
	public List<StallResponse> getAllStall(String merchantId) {
		List<Stall> stalls = stallRepository.findByMerchantId(merchantId);
		return stalls.stream().map(EntityDtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public StallResponse getStallById(String stallId) {
		Stall stall = stallRepository.findById(stallId)
				.orElseThrow(() -> new ApiNotFoundException(stallId, "id", "Stall"));
		return EntityDtoMapper.toDto(stall);
	}

	@Override
	public List<StallResponse> getStallByMerchant(Merchant merchant) {
		List<Stall> stalls = stallRepository.findByMerchant(merchant);
		return stalls.stream().map(EntityDtoMapper::toDto)
				.collect(Collectors.toList());
	}

	@Override
	public Page<StallResponse> getAllStall(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		Page<Stall> pageStall = stallRepository.findAll(pageable);
		List<StallResponse> stallDtos = pageStall.getContent().stream()
				.map(EntityDtoMapper::toDto)
				.collect(Collectors.toList());
		log.info("{}", stallDtos);
		return new PageImpl<>(stallDtos, pageable, pageStall.getTotalElements());
	}
}
