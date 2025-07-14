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
	@Pattern(regexp = "^(\\\\+62|62|0)8[1-9][0-9]{6,9}$", message = "Phone number must start with +62, 62, or 0 and follow Indonesian mobile number format.")
	private String phone;
}
