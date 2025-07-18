package com.iffat.enigma.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.iffat.enigma.security.JwtUtils;
import com.iffat.enigma.util.TestUtil;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.springframework.http.HttpHeaders.AUTHORIZATION;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class StorageLocationControllerTest {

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

	/**
	 * Lokasi penitipan memiliki kapasitas maksimum
	 * Lokasi menyimpan informasi jam operasional
	 * Menambahkan lokasi penitipan
	 */
	@Order(1)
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
					assertNotNull(data);

					assertEquals(request.get("name"), data.get("name"));
					assertEquals(request.get("capacity"), data.get("capacity"));

					String openTime = data.get("openTime").toString();
					String closeTime = data.get("closeTime").toString();

					assertEquals(request.get("openTime"), openTime);
					assertEquals(request.get("closeTime"), closeTime);
				});
	}
}