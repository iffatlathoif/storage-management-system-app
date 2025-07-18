package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.CustomUserDetails;
import com.iffat.enigma.dto.request.AuthRequest;
import com.iffat.enigma.dto.response.LoginResponse;
import com.iffat.enigma.dto.response.RegisterResponse;
import com.iffat.enigma.entity.Admin;
import com.iffat.enigma.repository.AdminRepository;
import com.iffat.enigma.security.JwtUtils;
import com.iffat.enigma.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

	private final AdminRepository adminRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtUtils jwtUtils;
	private final AuthenticationManager authenticationManager;

	@Override
	public LoginResponse login(AuthRequest request) {
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
		);
		SecurityContextHolder.getContext().setAuthentication(authentication);
		CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
		String token = jwtUtils.generateTokenFromUsername(userDetails.getUsername());
		return LoginResponse.builder()
				.username(userDetails.getUsername())
				.role(getRoles(userDetails))
				.token(token)
				.build();
	}

	private List<String> getRoles(CustomUserDetails userDetails) {
		return userDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority)
				.toList();
	}

	@Override
	public RegisterResponse register(AuthRequest request) {
		Admin admin = Admin.builder()
				.username(request.getUsername())
				.password(passwordEncoder.encode(request.getPassword()))
				.role("ADMIN")
				.build();

		Admin savedAdmin = adminRepository.save(admin);
		return RegisterResponse.builder()
				.username(savedAdmin.getUsername())
				.role(savedAdmin.getRole())
				.build();
	}
}
