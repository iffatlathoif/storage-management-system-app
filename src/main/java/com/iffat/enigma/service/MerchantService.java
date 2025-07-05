package com.iffat.enigma.service;

import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;

import java.util.List;

public interface MerchantService {
	MerchantResponse create(MerchantRequest merchantRequest);
	List<MerchantResponse> getAllMerchants();
	MerchantResponse getMerchantById(String id);
}
