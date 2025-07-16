package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.request.StallRequest;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.StallMapper;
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

@Service
@RequiredArgsConstructor
@Slf4j
public class StallServiceImpl implements StallService {

	private final StallRepository stallRepository;
	private final MerchantService merchantService;

	@Override
	public StallResponse createByMerchantId(StallRequest request) {
		Merchant merchant = merchantService.getEntityById(request.getMerchantId());

		Stall stall = StallMapper.toEntity(request, merchant);
		stall.setCreatedAt(LocalDateTime.now());
		Stall savedStall = stallRepository.save(stall);

		return StallMapper.toDto(savedStall);
	}

	@Override
	public List<StallResponse> getAllStall(String merchantId) {
		Merchant merchant = merchantService.getEntityById(merchantId);
		return getStallByMerchant(merchant);
	}

	@Override
	public StallResponse getStallById(String stallId) {
		return StallMapper.toDto(getEntityById(stallId));
	}

	@Override
	public List<StallResponse> getStallByMerchant(Merchant merchant) {
		List<Stall> stalls = stallRepository.findByMerchant(merchant);
		return StallMapper.toDtoList(stalls);
	}

	@Override
	public Page<StallResponse> getAllStall(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		Page<Stall> pageStall = stallRepository.findAll(pageable);
		List<StallResponse> stallDtos = StallMapper.toDtoList(pageStall.getContent());

		return new PageImpl<>(stallDtos, pageable, pageStall.getTotalElements());
	}

	@Override
	public Stall getEntityById(String id) {
		return stallRepository.findById(id)
				.orElseThrow(() -> new ApiNotFoundException(id, "id", "Stall"));
	}
}
