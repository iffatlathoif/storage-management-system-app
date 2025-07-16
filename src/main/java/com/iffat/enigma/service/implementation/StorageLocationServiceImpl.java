package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.request.StorageLocationRequest;
import com.iffat.enigma.dto.response.StorageLocationResponse;
import com.iffat.enigma.entity.StorageLocation;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.StorageLocationMapper;
import com.iffat.enigma.repository.StorageLocationRepository;
import com.iffat.enigma.service.StorageLocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StorageLocationServiceImpl implements StorageLocationService {

	private final StorageLocationRepository storageLocationRepository;

	@Override
	public StorageLocationResponse createStorageLocation(StorageLocationRequest request) {
		StorageLocation storageLocation = StorageLocationMapper.toEntity(request);
		storageLocation.setCreatedAt(LocalDateTime.now());
		StorageLocation savedStorageLocation = storageLocationRepository.save(storageLocation);
		return StorageLocationMapper.toDto(savedStorageLocation);
	}

	@Override
	public StorageLocationResponse getStorageLocationById(String storageLocationId) {
		StorageLocation storageLocation = storageLocationRepository.findById(storageLocationId)
				.orElseThrow(() -> new ApiNotFoundException(storageLocationId, "id", "Storage Location"));
		return StorageLocationMapper.toDto(storageLocation);
	}
}
