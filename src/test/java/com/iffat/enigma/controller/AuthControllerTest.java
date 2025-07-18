package com.iffat.enigma.controller;

import com.iffat.enigma.security.JwtUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AuthControllerTest {

	@Autowired
	private JwtUtils jwtUtils;

	@Test
	void testGenerateToken() {
		String token = jwtUtils.generateTokenFromUsername("Test");
		assertNotNull(token);
		System.out.println(token);
	}
}