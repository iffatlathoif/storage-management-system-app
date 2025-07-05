package com.iffat.enigma.service;

import com.iffat.enigma.dto.MerchantRequest;
import com.iffat.enigma.dto.MerchantResponse;

public interface MerchantService {
	MerchantResponse create(MerchantRequest merchantRequest);
}
