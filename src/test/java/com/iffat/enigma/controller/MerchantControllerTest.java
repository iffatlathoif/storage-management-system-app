package com.iffat.enigma.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iffat.enigma.constants.Constants;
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
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class MerchantControllerTest {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;
	private static String merchantId;

	/**
	 * Menambahkan data pedagang baru
	 * Melihat daftar dan detail pedagang
	 * Melihat semua pedagang
	 */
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
					String jsonResponse = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {
					});
					Map<String, Object> data = (Map<String, Object>) mapResponse.get("data");
					assertNull(mapResponse.get("errors"));
					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("phone"), data.get("phone"));
					merchantId = data.get("id").toString();
				});
	}

	@Order(2)
	@Test
	public void testCreateMerchantFailedBadRequest() throws Exception {
		Map<String, Object> request = new HashMap<>();

		mockMvc.perform(post("/api/v1/merchants")
						.contentType(MediaType.APPLICATION_JSON_VALUE)
						.accept(MediaType.APPLICATION_JSON_VALUE)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isBadRequest())
				.andDo(result -> {
					String jsonString = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonString, new TypeReference<>() {
					});
					Map<String, Object> data = (Map<String, Object>) mapResponse.get("data");
					assertNotNull(mapResponse.get("errors"));
					assertNull(data);
					assertEquals("Phone cannot be empty or null, Name cannot be empty or null", mapResponse.get("errors"));
				});
	}

	@Order(3)
	@Test
	public void testCreateMerchantFailedDataDuplicate() throws Exception {
		Map<String, Object> request = new HashMap<>();
		request.put("name", Constants.MERCHANT_NAME);
		request.put("phone", Constants.MERCHANT_PHONE);

		mockMvc.perform(post("/api/v1/merchants")
						.contentType(MediaType.APPLICATION_JSON_VALUE)
						.accept(MediaType.APPLICATION_JSON_VALUE)
						.content(objectMapper.writeValueAsString(request))
				).andExpectAll(status().isConflict())
				.andDo(result -> {
					String jsonString = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonString, new TypeReference<>() {
					});

					Map<String, Object> data = (Map<String, Object>) mapResponse.get("data");
					assertNotNull(mapResponse.get("errors"));
					assertNull(data);
				});
	}

	@Order(4)
	@Test
	public void testGetAllMerchants() throws Exception {
		String page = Constants.PAGE_NUMBER;
		String size = Constants.PAGE_SIZE;

		mockMvc.perform(get("/api/v1/merchants")
						.param("page", page)
						.param("size", size)
						.accept(MediaType.APPLICATION_JSON_VALUE))
				.andExpectAll(status().isOk())
				.andDo(result -> {
					String jsonString = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonString, new TypeReference<>() {
					});

					List<Object> data = (List<Object>) mapResponse.get("data");
					assertNull(mapResponse.get("errors"), "errors is not null");
					assertInstanceOf(List.class, data);
					assertNotNull(mapResponse.get("paging"), () -> "Paging is null");
				});
	}

	@Order(5)
	@Test
	public void testGetMerchantById() throws Exception {
		mockMvc.perform(get("/api/v1/merchants/" + "333d8261-f9d7-4a7d-b6a7-e36803ee9654").accept(MediaType.APPLICATION_JSON_VALUE))
				.andExpectAll(status().isOk())
				.andDo(result -> {
					String jsonString = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonString, new TypeReference<>() {
					});

					Map<String, Object> data = (Map<String, Object>) mapResponse.get("data");
					assertNull(mapResponse.get("errors"));
					assertNotNull(data.get("name"));
					assertNotNull(data.get("phone"));
				});
	}



	@Test
	void testGetStallByMerchantId() throws Exception {
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		mockMvc.perform(get("/api/v1/merchants/{merchantId}/stalls", merchantId)
						.contentType(MediaType.APPLICATION_JSON))
				.andExpectAll(status().isOk())
				.andDo(result -> {
					String jsonResponse = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {
					});
					List<Object> data = (List<Object>) mapResponse.get("data");
					assertNull(mapResponse.get("errors"));
					assertNotNull(data);
				});
	}
}