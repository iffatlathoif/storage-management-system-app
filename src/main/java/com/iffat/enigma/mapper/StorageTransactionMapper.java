package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.dto.response.StallResponse;
import com.iffat.enigma.dto.response.StorageLocationResponse;
import com.iffat.enigma.dto.response.StorageTransactionResponse;
import com.iffat.enigma.entity.Stall;
import com.iffat.enigma.entity.StorageLocation;
import com.iffat.enigma.entity.StorageTransaction;

public class StorageTransactionMapper {
	public static StorageTransaction toEntity(StorageTransactionRequest request) {
		return StorageTransaction.builder()
//				.startDate(request.getStartDate())
//				.endDate(request.getEndDate())
				.build();
	}

	public static StorageTransaction toEntity(StorageTransactionRequest request, StallResponse stallResponse, StorageLocationResponse storageLocationResponse) {
		Stall stall = StallMapper.toEntity(stallResponse);
		StorageLocation storageLocation = StorageLocationMapper.toEntity(storageLocationResponse);
		return StorageTransaction.builder()
				.startDate(request.getStartDate())
				.endDate(request.getEndDate())
				.stall(stall)
				.storageLocation(storageLocation)
				.build();
	}

	public static StorageTransaction toEntity(StorageTransactionResponse storageTransactionResponse) {
		return StorageTransaction.builder()
				.id(storageTransactionResponse.getTransactionId())
				.startDate(storageTransactionResponse.getStartDate())
				.endDate(storageTransactionResponse.getEndDate())
				.monthlyPrice(storageTransactionResponse.getMonthlyPrice())
				.totalPrice(storageTransactionResponse.getTotalPrice())
				.status(storageTransactionResponse.getStatus())
				.stall(StallMapper.toEntity(storageTransactionResponse.getStall()))
				.storageLocation(StorageLocationMapper.toEntity(storageTransactionResponse.getLocation()))
				.createdAt(storageTransactionResponse.getCreatedAt())
				.build();
	}

	public static StorageTransactionResponse toDto(StorageTransaction storageTransaction, StallResponse stallResponse, StorageLocationResponse storageLocationResponse, PaymentResponse paymentResponse) {
		return StorageTransactionResponse.builder()
				.transactionId(storageTransaction.getId())
				.startDate(storageTransaction.getStartDate())
				.endDate(storageTransaction.getEndDate())
				.monthlyPrice(storageTransaction.getMonthlyPrice())
				.totalPrice(storageTransaction.getTotalPrice())
				.status(storageTransaction.getStatus())
				.stall(stallResponse)
				.location(storageLocationResponse)
				.payment(paymentResponse)
				.createdAt(storageTransaction.getCreatedAt())
				.build();
	}

	public static StorageTransactionResponse toDto(StorageTransaction storageTransaction) {
		return StorageTransactionResponse.builder()
				.transactionId(storageTransaction.getId())
				.startDate(storageTransaction.getStartDate())
				.endDate(storageTransaction.getEndDate())
				.monthlyPrice(storageTransaction.getMonthlyPrice())
				.totalPrice(storageTransaction.getTotalPrice())
				.status(storageTransaction.getStatus())
				.createdAt(storageTransaction.getCreatedAt())
				.stall(StallMapper.toDto(storageTransaction.getStall()))
				.location(StorageLocationMapper.toDto(storageTransaction.getStorageLocation()))
				.build();
	}
}
