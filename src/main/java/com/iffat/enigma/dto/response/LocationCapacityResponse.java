package com.iffat.enigma.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationCapacityResponse {
	private String locationId;
	private String locationName;
	private int totalCapacity;
	private int occupied;
	private int available;
}
