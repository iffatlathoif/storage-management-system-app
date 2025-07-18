package com.iffat.enigma.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iffat.enigma.constants.Constants;
import com.iffat.enigma.security.JwtUtils;
import com.iffat.enigma.util.TestUtil;
import org.apache.tomcat.util.http.parser.TE;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class MerchantControllerTest {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private JwtUtils jwtUtils;
	private static String merchantId;
	private static String token;

	@BeforeEach
	void setUp() {
		token = "Bearer " + jwtUtils.generateTokenFromUsername("iffat");
	}

	/**
	 * Menambahkan data pedagang baru
	 * Melihat daftar dan detail pedagang
	 * Melihat semua pedagang
	 */


	@Order(1)
	@Test
	void testCreateMerchant() throws Exception {
		String phone = TestUtil.generateRandomNumberWithLength(8, 12);
		Map<String, Object> request = new HashMap<>();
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
	public void testCreateMerchantFailedBadRequest() throws Exception {
		Map<String, Object> request = new HashMap<>();

		mockMvc.perform(post("/api/v1/merchants")
						.header(AUTHORIZATION, token)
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
					assertTrue(mapResponse.get("errors").toString().contains("Name cannot be empty or null"));
					assertTrue(mapResponse.get("errors").toString().contains("Phone cannot be empty or null"));
				});
	}

	@Order(3)
	@Test
	public void testCreateMerchantFailedDataDuplicate() throws Exception {
		Map<String, Object> request = new HashMap<>();
		request.put("name", Constants.MERCHANT_NAME);
		request.put("phone", Constants.MERCHANT_PHONE);

		mockMvc.perform(post("/api/v1/merchants")
						.header(AUTHORIZATION, token)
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
						.header(AUTHORIZATION, token)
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
		mockMvc.perform(get("/api/v1/merchants/" + "333d8261-f9d7-4a7d-b6a7-e36803ee9654").accept(MediaType.APPLICATION_JSON_VALUE)
						.header(AUTHORIZATION, token))
				.andExpectAll(status().isOk())
				.andDo(result -> {
					Map<String, Object> data = TestUtil.extractData(result, objectMapper);
					assertNotNull(data);

					assertNotNull(data.get("name"));
					assertNotNull(data.get("phone"));
				});
	}


	@Test
	void testGetStallByMerchantId() throws Exception {
		merchantId = merchantId == null ? Constants.MERCHANT_ID : merchantId;
		mockMvc.perform(get("/api/v1/merchants/{merchantId}/stalls", merchantId)
						.header(AUTHORIZATION, token)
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