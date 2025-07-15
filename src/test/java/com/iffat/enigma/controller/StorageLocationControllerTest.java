package com.iffat.enigma.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class StorageLocationControllerTest {

	@Autowired
	private MockMvc mockMvc;
	@Autowired
	private ObjectMapper objectMapper;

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
					assertEquals(request.get("capacity"), data.get("capacity"));

					String openTime = data.get("openTime").toString();
					String closeTime = data.get("closeTime").toString();

					assertEquals(request.get("openTime"), parseTimeInString(openTime));
					assertEquals(request.get("closeTime"), parseTimeInString(closeTime));
				});
	}

	private String parseTimeInString(String time) {
		return LocalTime.parse(time).toString();
	}
}