package com.iffat.enigma.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iffat.enigma.constants.Constants;
import com.iffat.enigma.enumeration.Size;
import com.iffat.enigma.security.JwtUtils;
import com.iffat.enigma.util.TestUtil;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class StorageTransactionControllerTest {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;
	private static String merchantId;
	private static String stallSmallId;
	private static String stallLargeId;
	private static String locationId;
	private static String transactionId;
	@Autowired
	private JwtUtils jwtUtils;
	private static String token;

	@BeforeEach
	void setUp() {
		token = "Bearer " + jwtUtils.generateTokenFromUsername("iffat");
	}

	@Order(1)
	@Test
	void testCreateMerchant() throws Exception {
		Map<String, Object> request = new HashMap<>();
		String phone = TestUtil.generateRandomNumberWithLength(8, 12);
		request.put("name", Constants.MERCHANT_NAME);
		request.put("phone", phone);

		mockMvc.perform(post("/api/v1/merchants")
						.header(AUTHORIZATION, token)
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
		mockMvc.perform(post("/api/v1/stalls", merchantId)
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("phone"), data.get("phone"));
					stallSmallId = data.get("id").toString();
				});
	}

	@Order(3)
	@Test
	void testCreateLargeStallByMerchantId() throws Exception {
		Map<String, Object> request = new HashMap<>();
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		request.put("merchantId", merchantId);
		request.put("name", "stall B");
		request.put("size", "LARGE");
		mockMvc.perform(post("/api/v1/stalls", merchantId)
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("phone"), data.get("phone"));
					stallLargeId = data.get("id").toString();
				});
	}

	@Order(4)
	@Test
	void testCreateStorageLocation() throws Exception {
		Map<String, Object> request = new HashMap<>();
		request.put("name", "Location A");
		request.put("capacity", 5);
		request.put("openTime", "04:00");
		request.put("closeTime", "17:00");

		mockMvc.perform(post("/api/v1/storage-locations")
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);

					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("capacity"), data.get("capacity"));
					locationId = data.get("id").toString();
				});
	}

	/**
	 * Penitipan dilakukan berdasarkan periode tanggal (minimal satu bulan)
	 * Gerobak tidak boleh dititipkan di lebih dari satu lokasi secara bersamaan
	 * Sistem harus menghitung biaya penitipan otomatis berdasarkan ukuran dan lama penitipan:
	 * Gerobak kecil: Rp 200.000 per bulan
	 * Gerobak besar: Rp 300.000 per bulan
	 * Membuat transaksi penitipan
	 */

	@Order(5)
	@Test
	void testCreateTransactionWithSmallStall() throws Exception {
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		stallSmallId = stallSmallId == null ? Constants.STALL_ID : stallSmallId;
		Map<String, Object> request = new HashMap<>();
		request.put("stallId", stallSmallId);
		request.put("storageLocationId", locationId);
		request.put("startDate", Constants.CURRENT_DATE);
		request.put("endDate", Constants.NEXT_MONTH);

		mockMvc.perform(post("/api/v1/storage-transactions")
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					Map<String, Object> stall = (Map<String, Object>) data.get("stall");
					assertNotNull(stall);
					Size currentSize = Size.valueOf(stall.get("size").toString());
					assertEquals("200000", currentSize.getPrice());
					transactionId = data.get("transactionId").toString();
				});
	}

	@Order(6)
	@Test
	void testCreateTransactionWithLargeStall() throws Exception {
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		stallLargeId = stallLargeId == null ? Constants.STALL_ID : stallLargeId;
		Map<String, Object> request = new HashMap<>();
		request.put("stallId", stallLargeId);
		request.put("storageLocationId", locationId);
		request.put("startDate", Constants.CURRENT_DATE);
		request.put("endDate", Constants.NEXT_MONTH);

		mockMvc.perform(post("/api/v1/storage-transactions")
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isCreated())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					Map<String, Object> stall = (Map<String, Object>) data.get("stall");
					assertNotNull(stall);
					Size currentSize = Size.valueOf(stall.get("size").toString());
					assertEquals("300000", currentSize.getPrice());
				});
	}

	@Order(7)
	@Test
	void testCreateTransactionLessOneMonth() throws Exception {
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		stallLargeId = stallLargeId == null ? Constants.STALL_ID : stallLargeId;
		Map<String, Object> request = new HashMap<>();
		request.put("stallId", stallLargeId);
		request.put("storageLocationId", locationId);
		request.put("startDate", Constants.CURRENT_DATE);
		request.put("endDate", Constants.NEXT_MONTH_MIN_DAYS);

		mockMvc.perform(post("/api/v1/storage-transactions")
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isBadRequest())
				.andDo(result -> {
					String jsonResponse = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {
					});
					Map<String, Object> data = (Map<String, Object>) mapResponse.get("data");
					assertNotNull(mapResponse.get("errors"));
					assertNull(data);
					assertEquals("The storage period must be at least one month.", mapResponse.get("errors"));
				});
	}

	/**
	 * Gerobak tidak boleh dititipkan di lebih dari satu lokasi secara bersamaan
	 */
	@Order(8)
	@Test
	void testCreateTransactionWithStallAlreadyExists() throws Exception {
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		stallLargeId = stallLargeId == null ? Constants.STALL_ID : stallLargeId;
		Map<String, Object> request = new HashMap<>();
		request.put("stallId", stallLargeId);
		request.put("storageLocationId", locationId);
		request.put("startDate", Constants.CURRENT_DATE);
		request.put("endDate", Constants.NEXT_MONTH);

		mockMvc.perform(post("/api/v1/storage-transactions")
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isBadRequest())
				.andDo(result -> {
					String jsonResponse = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {
					});
					Map<String, Object> data = (Map<String, Object>) mapResponse.get("data");
					assertNotNull(mapResponse.get("errors"));
					assertNull(data);
					assertEquals("A Stall cannot be stored in multiple locations on the same date.", mapResponse.get("errors"));
				});
	}

	@Order(9)
	@Test
	void testCompletePaymentWithCASH() throws Exception {
		Map<String, Object> request = new HashMap<>();
		request.put("paymentMethod", "CASH");

		mockMvc.perform(put("/api/v1/storage-transactions/{transactionId}/pay", transactionId)
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
						.accept(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isOk())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertEquals("CASH", data.get("paymentMethod").toString());
				});
	}

	@Order(10)
	@Test
	void testGetPaymentAndTransactionByMerchant() throws Exception {
		mockMvc.perform(get("/api/v1/storage-transactions/storage-history")
						.header(AUTHORIZATION, token)
						.queryParam("merchantId", merchantId)
						.contentType(MediaType.APPLICATION_JSON)
				).andExpectAll(status().isOk())
				.andDo(result -> {
					String jsonResponse = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {
					});
					List<Object> data = (List<Object>) mapResponse.get("data");
					assertNull(mapResponse.get("errors"));
					assertNotNull(data);
				});

	}

	@Order(11)
	@Test
	void testGetCapacityAvailable() throws Exception {
		mockMvc.perform(get("/api/v1/storage-transactions/storage-locations/{id}/capacity", locationId)
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
				).andExpectAll(status().isOk())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertEquals(5, data.get("totalCapacity"));
					assertEquals(2, data.get("occupied"));
				});

	}

	@Test
	void testGetActiveStall() throws Exception {
		mockMvc.perform(get("/api/v1/storage-transactions/active-stalls")
						.header(AUTHORIZATION, token)
						.contentType(MediaType.APPLICATION_JSON)
				).andExpectAll(status().isOk())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);
					assertTrue((Integer) (data.get("activeStallCount")) > 0);
				});
	}
}