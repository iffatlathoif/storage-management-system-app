package com.iffat.enigma.service;

import com.iffat.enigma.dto.request.AuthRequest;
import com.iffat.enigma.dto.response.LoginResponse;
import com.iffat.enigma.dto.response.RegisterResponse;

public interface AuthService {
	LoginResponse login(AuthRequest request);
	RegisterResponse register(AuthRequest request);
}
