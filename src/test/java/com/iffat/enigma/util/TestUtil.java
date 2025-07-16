package com.iffat.enigma.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertNull;

public class TestUtil {

	public static Map<String, Object> extractData(MvcResult result, ObjectMapper objectMapper) throws Exception {
		String json = result.getResponse().getContentAsString();
		Map<String, Object> response = objectMapper.readValue(json, new TypeReference<>(){});
		assertNull(response.get("errors"));
		return (Map<String, Object>) response.get("data");
	}
}
