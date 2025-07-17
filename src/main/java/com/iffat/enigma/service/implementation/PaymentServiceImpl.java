package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.request.PaymentRequest;
import com.iffat.enigma.dto.response.MonthlyRevenueResponse;
import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.entity.Payment;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.PaymentMapper;
import com.iffat.enigma.repository.PaymentRepository;
import com.iffat.enigma.service.PaymentService;
import com.iffat.enigma.service.StorageTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository paymentRepository;
	private StorageTransactionService storageTransactionService;

	@Override
	public PaymentResponse createPayment(Payment payment) {
		Payment savedPayment = paymentRepository.save(payment);
		return PaymentMapper.toDto(savedPayment);
	}

	@Transactional
	@Override
	public PaymentResponse completePayment(String storageTransactionId, PaymentRequest request) {
		StorageTransaction storageTransaction = storageTransactionService.getEntityById(storageTransactionId);
		storageTransaction.setStatus(Status.PAID);
		Payment payment = paymentRepository.findByStorageTransaction(storageTransaction).orElseThrow(() -> new ApiNotFoundException(storageTransactionId, "transactionId", "Payment"));

		boolean isPending = payment.getStatus() == Status.PENDING;
		if (!isPending) {
			throw new IllegalStateException("Payment has already been completed");
		}
		payment.setStatus(Status.PAID);
		payment.setPaymentDate(LocalDateTime.now());
		payment.setPaymentMethod(request.getPaymentMethod());
		return createPayment(payment);
	}

	@Override
	public List<MonthlyRevenueResponse> getMonthlyRevenue(String year) {
		List<Object[]> monthlyRevenues = paymentRepository.getMonthlyRevenue(year);
		List<MonthlyRevenueResponse> monthlyRevenueResponses = new ArrayList<>();
		monthlyRevenues.forEach(req -> {
			String month = (String) req[0];
			BigDecimal totalRevenue = (BigDecimal) req[1];
			monthlyRevenueResponses.add(MonthlyRevenueResponse.builder()
					.month(month)
					.totalRevenue(totalRevenue)
					.build());
		});
		return monthlyRevenueResponses;
	}

	@Lazy
	@Autowired
	public void setStorageTransactionService(StorageTransactionService storageTransactionService) {
		this.storageTransactionService = storageTransactionService;
	}
}
