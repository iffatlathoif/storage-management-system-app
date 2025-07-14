package com.iffat.enigma.dto.response;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MonthlyRevenueResponse {
	private String month;
	private BigDecimal totalRevenue;
}
