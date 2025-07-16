package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.request.PaymentRequest;
import com.iffat.enigma.dto.response.PaymentResponse;
import com.iffat.enigma.dto.response.StorageTransactionResponse;
import com.iffat.enigma.entity.Payment;
import com.iffat.enigma.entity.StorageTransaction;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.exception.ApiNotFoundException;
import com.iffat.enigma.mapper.PaymentMapper;
import com.iffat.enigma.mapper.StorageTransactionMapper;
import com.iffat.enigma.repository.PaymentRepository;
import com.iffat.enigma.service.PaymentService;
import com.iffat.enigma.service.StorageTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
		StorageTransactionResponse transactionDto = storageTransactionService.getTransactionById(storageTransactionId);
		StorageTransaction storageTransaction = StorageTransactionMapper.toEntity(transactionDto);
		storageTransaction.setStatus(Status.PAID);
		Payment payment = paymentRepository.findByStorageTransaction(storageTransaction).orElseThrow(() -> new ApiNotFoundException(storageTransactionId, "transactionId", "Payment"));

		boolean isPending = payment.getStatus() == Status.PENDING;
		if (!isPending) {
			throw new RuntimeException("PAID");
		}
		payment.setStatus(Status.PAID);
		payment.setPaymentMethod(request.getPaymentMethod());
		return createPayment(payment);
	}

	@Lazy
	@Autowired
	public void setStorageTransactionService(StorageTransactionService storageTransactionService) {
		this.storageTransactionService = storageTransactionService;
	}
}
