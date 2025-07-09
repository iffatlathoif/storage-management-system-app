package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.PaymentResponse;
import com.iffat.enigma.entity.Payment;
import com.iffat.enigma.mapper.EntityDtoMapper;
import com.iffat.enigma.repository.PaymentRepository;
import com.iffat.enigma.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository paymentRepository;

	@Override
	public PaymentResponse createPayment(Payment payment) {
		Payment savedPayment = paymentRepository.save(payment);
		return EntityDtoMapper.toDto(savedPayment);
	}
}
