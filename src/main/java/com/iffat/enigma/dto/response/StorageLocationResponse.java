package com.iffat.enigma.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StorageLocationResponse {
	private String id;
	private String name;
	private Integer capacity;
	private LocalTime openTime;
	private LocalTime closeTime;
	private LocalDateTime createdAt;
}
