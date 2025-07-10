package com.iffat.enigma.service;

import com.iffat.enigma.dto.PaymentRequest;
import com.iffat.enigma.dto.PaymentResponse;
import com.iffat.enigma.entity.Payment;

public interface PaymentService {
	PaymentResponse createPayment(Payment payment);
	PaymentResponse completePayment(String storageTransactionId, PaymentRequest request);
}
