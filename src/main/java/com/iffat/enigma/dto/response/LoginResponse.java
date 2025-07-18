package com.iffat.enigma.dto.response;

import com.iffat.enigma.dto.CustomUserDetails;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {
	private String username;
	private List<String> role;
	private String token;
}
