package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.MerchantResponse;
import com.iffat.enigma.dto.StallResponse;
import com.iffat.enigma.dto.StorageTransactionResponse;
import com.iffat.enigma.entity.Merchant;
import com.iffat.enigma.entity.Stall;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.service.MerchantService;
import com.iffat.enigma.service.ReportService;
import com.iffat.enigma.service.StallService;
import com.iffat.enigma.service.StorageTransactionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ReportServiceImpl implements ReportService {

	private final MerchantService merchantService;
	private final StallService stallService;
	private final StorageTransactionService storageTransactionService;

	@Override
	public List<StorageTransactionResponse> getStorageAndPaymentByMerchant(String merchantId) {
		// Get Merchant By ID
		MerchantResponse merchantDto = merchantService.getMerchantById(merchantId);
		Merchant merchant = EntityDtoMapper.toEntity(merchantDto);

		// Get Stall By Merchant
		List<StallResponse> stallDto = stallService.getStallByMerchant(merchant);
		List<String> stallIds = stallDto.stream()
				.map(EntityDtoMapper::toEntity)
				.toList()
				.stream().map(Stall::getId)
				.toList();
		// Get Transaction By Stall Ids
		return storageTransactionService.getTransactionByStallIds(stallIds);
	}
}
