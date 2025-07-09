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
	private List<StorageTransactionDetailsRequest> storageTransactions;
	private PaymentMethod paymentMethod;
}
