package com.iffat.enigma.controller;

import com.iffat.enigma.dto.*;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.service.ReportService;
import com.iffat.enigma.service.implementation.ReportServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportController {

	private final ReportService reportService;

	@GetMapping("merchants/{merchantId}/storage-history")
	public ResponseEntity<ApiResponse<List<StorageTransactionResponse>>> getStorageAndPaymentByMerchant(@PathVariable String merchantId) {
		List<StorageTransactionResponse> storageTransactionResponses = reportService.getStorageAndPaymentByMerchant(merchantId);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<StorageTransactionResponse>>builder()
						.data(storageTransactionResponses)
						.build());
	}

	@GetMapping("/monthly-revenue")
	public ResponseEntity<ApiResponse<List<MonthlyRevenueResponse>>> getMonthlyRevenueByYear(@RequestParam("year") String year) {
		List<MonthlyRevenueResponse> monthlyRevenue = reportService.getMonthlyRevenue(year);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<List<MonthlyRevenueResponse>>builder()
						.data(monthlyRevenue)
						.build());
	}

	@GetMapping("/active-stalls")
	public ResponseEntity<ApiResponse<ActiveStallCountResponse>> getActiveStall() {
		ActiveStallCountResponse activeStallDto = reportService.activeStallCountByPaid(Status.PAID);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<ActiveStallCountResponse>builder()
						.data(activeStallDto)
						.build());
	}

	@GetMapping("/storage-location/{storageLocationId}/capacity")
	public ResponseEntity<LocationCapacityResponse> getCapacityAvailable(@PathVariable String storageLocationId) {
		LocationCapacityResponse availableCapacityByLocationDto = reportService.getAvailableCapacityByLocation(storageLocationId);
		return ResponseEntity.status(HttpStatus.OK)
				.body(availableCapacityByLocationDto);
	}
}
