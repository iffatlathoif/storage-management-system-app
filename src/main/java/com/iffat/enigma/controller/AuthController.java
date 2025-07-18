package com.iffat.enigma.controller;

import com.iffat.enigma.dto.request.AuthRequest;
import com.iffat.enigma.dto.response.ApiResponse;
import com.iffat.enigma.dto.response.LoginResponse;
import com.iffat.enigma.dto.response.RegisterResponse;
import com.iffat.enigma.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;

	@PostMapping("/login")
	public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody AuthRequest request) {
		LoginResponse loginDto = authService.login(request);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.<LoginResponse>builder()
						.data(loginDto)
						.build());
	}

	@PostMapping("/register")
	public ResponseEntity<ApiResponse<RegisterResponse>> register(@Valid @RequestBody AuthRequest request) {
		RegisterResponse registerDto = authService.register(request);
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.<RegisterResponse>builder()
						.data(registerDto)
						.build());
	}
}
