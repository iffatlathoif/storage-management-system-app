package com.iffat.enigma.service.implementation;

import com.iffat.enigma.dto.CustomUserDetails;
import com.iffat.enigma.entity.Admin;
import com.iffat.enigma.repository.AdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsServiceImpl implements UserDetailsService {

	private final AdminRepository adminRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<Admin> optionalAdmin = adminRepository.findByUsername(username);
		if (optionalAdmin.isPresent()) {
			Admin admin = optionalAdmin.get();
			return new CustomUserDetails(admin);
		}
		throw new UsernameNotFoundException("User not found");
	}
}
