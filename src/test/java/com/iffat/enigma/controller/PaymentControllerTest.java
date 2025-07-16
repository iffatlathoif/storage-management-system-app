package com.iffat.enigma.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.iffat.enigma.constants.Constants;
import com.iffat.enigma.enumeration.PaymentMethod;
import com.iffat.enigma.enumeration.Size;
import com.iffat.enigma.enumeration.Status;
import com.iffat.enigma.util.TestUtil;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class PaymentControllerTest {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;

	/**
	 * Setiap transaksi penitipan harus dibayar
	 * Sistem harus mencatat metode pembayaran dan statusnya:
	 * Metode: tunai, transfer, qris
	 * Status: pending, lunas, gagal
	 * Mencatat pembayaran
	 * Melihat status pembayaran
	 * Pembayaran harus bisa dicatat dan dicek statusnya
	 */

	private static String merchantId;
	private static String stallId;
	private static String locationId;
	private static String transactionId;

	@Order(1)
	@Test
	void testCreateMerchant() throws Exception {
		Map<String, Object> request = new HashMap<>();
		request.put("name", Constants.MERCHANT_NAME);
		request.put("phone", Constants.MERCHANT_PHONE);

		mockMvc.perform(post("/api/v1/merchants")
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("phone"), data.get("phone"));
					merchantId = data.get("id").toString();
				});
	}

	@Order(2)
	@Test
	void testCreateSmallStallByMerchantId() throws Exception {
		Map<String, Object> request = new HashMap<>();
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		request.put("merchantId", merchantId);
		request.put("name", "stall A");
		request.put("size", "SMALL");
		mockMvc.perform(post("/api/v1/stalls")
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("size"), data.get("size"));
					stallId = data.get("id").toString();
				});
	}

	@Order(3)
	@Test
	void testCreateStorageLocation() throws Exception {
		Map<String, Object> request = new HashMap<>();
		request.put("name", "Location A");
		request.put("capacity", 5);
		request.put("openTime", "04:00");
		request.put("closeTime", "17:00");

		mockMvc.perform(post("/api/v1/storage-locations")
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("capacity"), data.get("capacity"));
					locationId = data.get("id").toString();
				});
	}

	@Order(4)
	@Test
	void testCreateTransactionPending() throws Exception {
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		stallId = stallId == null ? Constants.STALL_ID : stallId;
		Map<String, Object> request = new HashMap<>();
		request.put("stallId", stallId);
		request.put("storageLocationId", locationId);
		request.put("startDate", "2025-07-14");
		request.put("endDate", "2025-08-14");

		mockMvc.perform(post("/api/v1/storage-transactions")
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					Map<String, Object> stall = (Map<String, Object>) data.get("stall");
					assertNotNull(stall);

					String status = data.get("status").toString();
					assertEquals("PENDING", status);
					Size currentSize = Size.valueOf(stall.get("size").toString());
					assertEquals("200000", currentSize.getPrice());
					transactionId = data.get("transactionId").toString();
				});
	}

	@Order(5)
	@Test
	void testCompletePaymentWithTransfer() throws Exception {
		Map<String, Object> request = new HashMap<>();
		request.put("paymentMethod", "TRANSFER");

		mockMvc.perform(put("/api/v1/payments/storage-transaction/{id}/pay", transactionId)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isOk())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					String paymentMethod = data.get("paymentMethod").toString();
					String status = data.get("status").toString();
					assertEquals(PaymentMethod.TRANSFER.name(), paymentMethod);
					assertEquals(Status.PAID.name(), status);
				});
	}
}