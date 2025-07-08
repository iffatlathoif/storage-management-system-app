package com.iffat.enigma.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StorageTransactionResponse {
	private String id;
	private LocalDate startDate;
	private LocalDate endDate;
	private BigDecimal monthlyPrice;
	private BigDecimal totalPrice;
	private LocalDateTime createdAt;
	private StallResponse stall;
	private StorageLocationResponse storageLocation;
}
