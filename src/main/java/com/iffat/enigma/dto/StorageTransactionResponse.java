package com.iffat.enigma.dto;

import com.iffat.enigma.enumeration.Status;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StorageTransactionResponse {
	private String transactionId;
	private LocalDate startDate;
	private LocalDate endDate;
	private BigDecimal monthlyPrice;
	private BigDecimal totalPrice;
	private Status status;
	private StallResponse stall;
	private StorageLocationResponse location;
	private PaymentResponse payment;
	private LocalDateTime createdAt;
}
