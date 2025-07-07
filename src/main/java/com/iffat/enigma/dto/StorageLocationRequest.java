package com.iffat.enigma.dto;

import lombok.*;

import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StorageLocationRequest {
	private String name;
	private Integer capacity;
	private LocalTime openTime;
	private LocalTime closeTime;
}
