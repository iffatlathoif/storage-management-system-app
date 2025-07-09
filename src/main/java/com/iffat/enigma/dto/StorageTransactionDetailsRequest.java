package com.iffat.enigma.dto;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StorageTransactionDetailsRequest {
	private String stallId;
	private String storageLocationId;
	private LocalDate startDate;
	private LocalDate endDate;
}
