package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.MerchantRequest;
import com.iffat.enigma.dto.response.MerchantResponse;
import org.springframework.data.domain.Page;

public interface MerchantService {
	MerchantResponse create(MerchantRequest merchantRequest);
	Page<MerchantResponse> getAllMerchants(int pageNum, int pageSize);
	MerchantResponse getMerchantById(String id);
}
