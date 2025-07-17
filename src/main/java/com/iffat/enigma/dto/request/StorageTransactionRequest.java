package com.iffat.enigma.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StorageTransactionRequest {
	@NotBlank(message = "Stall id cannot be empty or null")
	private String stallId;
	@NotBlank(message = "Storage Location id cannot be empty or null")
	private String storageLocationId;
	@NotNull(message = "Start date required")
	private LocalDate startDate;
	@NotNull(message = "End date required")
	private LocalDate endDate;
}
