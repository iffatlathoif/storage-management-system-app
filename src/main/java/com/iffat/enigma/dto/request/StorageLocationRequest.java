package com.iffat.enigma.dto.request;

import com.iffat.enigma.validator.ValidOpenCloseTime;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ValidOpenCloseTime(message = "Open time must be before close time")
public class StorageLocationRequest {
	@NotBlank(message = "Name cannot be empty or null")
	private String name;
	@NotNull(message = "Capacity is required.")
	@Min(value = 1, message = "Capacity must be at least 1.")
	private Integer capacity;
	@NotNull(message = "Open time is required.")
	private LocalTime openTime;
	@NotNull(message = "Close time is required.")
	private LocalTime closeTime;
}
