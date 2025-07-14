package com.iffat.enigma.dto.request;

import com.iffat.enigma.enumeration.Size;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StallRequest {
	@NotBlank(message = "Merchant Id cannot be empty or null")
	private String merchantId;
	@NotBlank(message = "Name cannot be empty or null")
	private String name;
	@NotBlank(message = "Size cannot be empty or null")
	private Size size;
}
