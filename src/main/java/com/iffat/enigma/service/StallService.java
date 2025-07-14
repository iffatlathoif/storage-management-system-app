package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.StallRequest;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.entity.Merchant;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StallService {
	StallResponse createStallByMerchantId(StallRequest stallRequest);
	List<StallResponse> getAllStall(String merchantId);
	StallResponse getStallById(String stallId);
	List<StallResponse> getStallByMerchant(Merchant merchant);
	Page<StallResponse> getAllStall(int page, int size);
}
