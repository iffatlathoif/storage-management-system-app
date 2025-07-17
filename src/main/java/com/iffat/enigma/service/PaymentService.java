package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.PaymentRequest;
import com.iffat.enigma.dto.response.MonthlyRevenueResponse;
import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.entity.Payment;

import java.util.List;

public interface PaymentService {
	PaymentResponse createPayment(Payment payment);
	PaymentResponse completePayment(String storageTransactionId, PaymentRequest request);
	List<MonthlyRevenueResponse> getMonthlyRevenue(String year);
}
