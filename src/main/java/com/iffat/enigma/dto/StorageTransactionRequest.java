package com.iffat.enigma.dto;

import com.iffat.enigma.enumeration.PaymentMethod;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StorageTransactionRequest {
	private String stallId;
	private String storageLocationId;
	private LocalDate startDate;
	private LocalDate endDate;
	private PaymentMethod paymentMethod;
}
