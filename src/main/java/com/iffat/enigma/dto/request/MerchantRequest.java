package com.iffat.enigma.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MerchantRequest {
	@NotBlank(message = "Name cannot be empty or null")
	private String name;
	@NotBlank(message = "Phone cannot be empty or null")
	@Pattern(regexp = "\\d{8,12}", message = "Phone number must be numeric and contain between 8 and 12 digits")
	private String phone;
}
