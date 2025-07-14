package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.PaymentRequest;
import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.entity.Payment;

public interface PaymentService {
	PaymentResponse createPayment(Payment payment);
	PaymentResponse completePayment(String storageTransactionId, PaymentRequest request);
}
