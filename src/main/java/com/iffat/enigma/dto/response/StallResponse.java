package com.iffat.enigma.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.iffat.enigma.enumeration.Size;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StallResponse {
	private String id;
	private String name;
	private Size size;
	private LocalDateTime createdAt;
	@JsonProperty("merchant")
	private MerchantResponse merchantResponse;
}
