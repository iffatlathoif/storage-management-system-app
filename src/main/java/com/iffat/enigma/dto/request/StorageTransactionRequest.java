package com.iffat.enigma.dto.request;

import com.iffat.enigma.validator.ValidDateRange;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ValidDateRange
public class StorageTransactionRequest {
	@NotBlank(message = "Stall id cannot be empty or null")
	private String stallId;
	@NotBlank(message = "Storage Location id cannot be empty or null")
	private String storageLocationId;
	@FutureOrPresent(message = "Date must be today or in the future")
	@NotNull(message = "Start date required")
	private LocalDate startDate;
	@NotNull(message = "End date required")
	private LocalDate endDate;
}
