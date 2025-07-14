package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.request.MerchantRequest;
import com.iffat.enigma.dto.request.StallRequest;
import com.iffat.enigma.dto.request.StorageLocationRequest;
import com.iffat.enigma.dto.request.StorageTransactionRequest;
import com.iffat.enigma.dto.response.*;
import com.iffat.enigma.entity.*;

public class EntityDtoMapper {
	// Merchant
	public static Merchant toEntity(MerchantRequest merchantRequest) {
		return Merchant.builder()
				.name(merchantRequest.getName())
				.phone(merchantRequest.getPhone())
				.build();
	}

	public static Merchant toEntity(MerchantResponse merchantResponse) {
		return Merchant.builder()
				.id(merchantResponse.getId())
				.name(merchantResponse.getName())
				.phone(merchantResponse.getPhone())
				.createdAt(merchantResponse.getCreatedAt())
				.build();
	}

	public static MerchantResponse toDto(Merchant merchant) {
		return MerchantResponse.builder()
				.id(merchant.getId())
				.name(merchant.getName())
				.phone(merchant.getPhone())
				.createdAt(merchant.getCreatedAt())
				.build();
	}

	// Stall
	public static Stall toEntity(StallRequest stallRequest, Merchant merchant) {
		return Stall.builder()
				.name(stallRequest.getName())
				.size(stallRequest.getSize())
				.merchant(merchant)
				.build();
	}

	public static Stall toEntity(StallResponse stallResponse) {
		Merchant merchant = toEntity(stallResponse.getMerchantResponse());
		return Stall.builder()
				.id(stallResponse.getId())
				.name(stallResponse.getName())
				.size(stallResponse.getSize())
				.createdAt(stallResponse.getCreatedAt())
				.merchant(merchant)
				.build();
	}

	public static StallResponse toDto(Stall stall) {
		MerchantResponse merchantResponse = toDto(stall.getMerchant());
		return StallResponse.builder()
				.id(stall.getId())
				.name(stall.getName())
				.size(stall.getSize())
				.createdAt(stall.getCreatedAt())
				.merchantResponse(merchantResponse)
				.build();
	}

	// Storage Location
	public static StorageLocation toEntity(StorageLocationRequest request) {
		return StorageLocation.builder()
				.name(request.getName())
				.capacity(request.getCapacity())
				.openTime(request.getOpenTime())
				.closeTime(request.getCloseTime())
				.build();
	}

	public static StorageLocation toEntity(StorageLocationResponse StorageLocationResponse) {
		return StorageLocation.builder()
				.id(StorageLocationResponse.getId())
				.name(StorageLocationResponse.getName())
				.capacity(StorageLocationResponse.getCapacity())
				.openTime(StorageLocationResponse.getOpenTime())
				.closeTime(StorageLocationResponse.getCloseTime())
				.createdAt(StorageLocationResponse.getCreatedAt())
				.build();
	}

	public static StorageLocationResponse toDto(StorageLocation storageLocation) {
		return StorageLocationResponse.builder()
				.id(storageLocation.getId())
				.name(storageLocation.getName())
				.capacity(storageLocation.getCapacity())
				.openTime(storageLocation.getOpenTime())
				.closeTime(storageLocation.getCloseTime())
				.createdAt(storageLocation.getCreatedAt())
				.build();
	}

	public static StorageTransaction toEntity(StorageTransactionRequest request) {
		return StorageTransaction.builder()
//				.startDate(request.getStartDate())
//				.endDate(request.getEndDate())
				.build();
	}

	public static StorageTransaction toEntity(StorageTransactionRequest request, StallResponse stallResponse, StorageLocationResponse storageLocationResponse) {
		Stall stall = EntityDtoMapper.toEntity(stallResponse);
		StorageLocation storageLocation = EntityDtoMapper.toEntity(storageLocationResponse);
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
				.stall(EntityDtoMapper.toEntity(storageTransactionResponse.getStall()))
				.storageLocation(EntityDtoMapper.toEntity(storageTransactionResponse.getLocation()))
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
				.stall(EntityDtoMapper.toDto(storageTransaction.getStall()))
				.location(EntityDtoMapper.toDto(storageTransaction.getStorageLocation()))
				.build();
	}

	public static PaymentResponse toDto(Payment payment) {
		return PaymentResponse.builder()
				.id(payment.getId())
				.amount(payment.getAmount())
				.paymentDate(payment.getPaymentDate())
				.status(payment.getStatus())
				.paymentMethod(payment.getPaymentMethod())
				.createdAt(payment.getCreatedAt())
				.build();
	}
}
