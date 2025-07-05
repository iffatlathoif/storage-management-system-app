package com.iffat.enigma.dto;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MerchantRequest {
	private String name;
	private String phone;
}
