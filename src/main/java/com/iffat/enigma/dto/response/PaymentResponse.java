package com.iffat.enigma.dto.response;

import com.iffat.enigma.enumeration.PaymentMethod;
import com.iffat.enigma.enumeration.Status;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {
	private String id;
	private BigDecimal amount;
	private LocalDateTime paymentDate;
	private Status status;
	private PaymentMethod paymentMethod;
	private LocalDateTime createdAt;
}
