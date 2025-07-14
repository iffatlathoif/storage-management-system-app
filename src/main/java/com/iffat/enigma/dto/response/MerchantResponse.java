package com.iffat.enigma.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MerchantResponse {
	private String id;
	private String name;
	private String phone;
	private LocalDateTime createdAt;
}
