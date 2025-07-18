package com.iffat.enigma.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iffat.enigma.security.JwtUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PaymentControllerTest {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private JwtUtils jwtUtils;
	private static String token;

	@BeforeEach
	void setUp() {
		token = "Bearer " + jwtUtils.generateTokenFromUsername("iffat");
	}

	@Test
	void testGetMonthlyRevenue() throws Exception {
		mockMvc.perform(get("/api/v1/payments/monthly-revenue")
						.header(AUTHORIZATION, token)
						.queryParam("year", "2025")
						.contentType(MediaType.APPLICATION_JSON)
				).andExpectAll(status().isOk())
				.andDo(result -> {
					String jsonResponse = result.getResponse().getContentAsString();
					Map<String, Object> mapResponse = objectMapper.readValue(jsonResponse, new TypeReference<Map<String, Object>>() {
					});
					List<Object> data = (List<Object>) mapResponse.get("data");
					assertNotNull(data);
				});
	}
}