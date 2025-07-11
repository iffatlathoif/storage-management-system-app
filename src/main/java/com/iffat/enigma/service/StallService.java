package com.iffat.enigma.service;

import com.iffat.enigma.dto.StallRequest;
import com.iffat.enigma.dto.StallResponse;
import com.iffat.enigma.entity.Merchant;

import java.util.List;

public interface StallService {
	StallResponse createStallByMerchantId(String merchantId, StallRequest stallRequest);
	List<StallResponse> getAllStall(String merchantId);
	StallResponse getStallById(String stallId);
	List<StallResponse> getStallByMerchant(Merchant merchant);
}
