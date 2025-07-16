package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.StallRequest;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StallService {
	// dto
	StallResponse createByMerchantId(StallRequest stallRequest);
	List<StallResponse> getAllStall(String merchantId);
	StallResponse getStallById(String stallId);
	List<StallResponse> getStallByMerchant(Merchant merchant);
	Page<StallResponse> getAllStall(int page, int size);
	// entity
	Stall getEntityById(String id);
}
