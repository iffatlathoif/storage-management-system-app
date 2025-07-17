package com.iffat.enigma.controller;

import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.dto.response.MonthlyRevenueResponse;
import com.iffat.enigma.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

	private final PaymentService paymentService;

	@GetMapping("/monthly-revenue")
	public ResponseEntity<ApiResponse<List<MonthlyRevenueResponse>>> getMonthlyRevenueByYear(@RequestParam("year") String year) {
		List<MonthlyRevenueResponse> monthlyRevenue = paymentService.getMonthlyRevenue(year);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<MonthlyRevenueResponse>>builder()
						.data(monthlyRevenue)
						.build());
	}
}
