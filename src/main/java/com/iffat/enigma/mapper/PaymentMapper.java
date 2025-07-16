package com.iffat.enigma.mapper;

import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.entity.Payment;

public class PaymentMapper {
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
