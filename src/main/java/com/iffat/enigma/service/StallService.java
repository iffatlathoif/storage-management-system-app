package com.iffat.enigma.service;

import com.iffat.enigma.dto.StallRequest;
import com.iffat.enigma.dto.StallResponse;

public interface StallService {
	StallResponse createStallByMerchantId(String merchantId, StallRequest stallRequest);
	StallResponse getStallById(String stallId);
}
