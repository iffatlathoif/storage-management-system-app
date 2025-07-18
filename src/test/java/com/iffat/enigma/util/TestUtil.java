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

	public static String generateRandomNumberWithLength(int minLength, int maxLength) {
		int length = (int) (Math.random() * (maxLength - minLength + 1)) + minLength;

		StringBuilder sb = new StringBuilder();
		sb.append((int) (Math.random() * 9) + 1);

		for (int i = 1; i < length; i++) {
			sb.append((int) (Math.random() * 10));
		}

		return sb.toString(); //
	}
}
