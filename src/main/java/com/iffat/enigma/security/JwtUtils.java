package com.iffat.enigma.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
@Slf4j
public class JwtUtils {
	private final SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS512);

	@Value("${enigma.jwt-expiration}")
	private Integer jwtExpiration;

	public String generateTokenFromUsername(String username) {
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + jwtExpiration))
				.signWith(key, SignatureAlgorithm.HS512)
				.compact();
	}

	public String getUsernameByToken(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getSubject();
	}

	public boolean validateJwtToken(String token) {
		try {
			Jwts.parserBuilder().setSigningKey(key).build()
					.parseClaimsJws(token);
			return true;
		} catch (MalformedJwtException e) {
			log.error("Invalid JWT Token: {}", e.getMessage());
		} catch (ExpiredJwtException e) {
			log.error("JWT Token is expired: {}", e.getMessage());
		} catch (UnsupportedJwtException e) {
			log.error("JWT Token is unsupported: {}", e.getMessage());
		} catch (IllegalArgumentException e) {
			log.error("JWT Token string is empty: {}", e.getMessage());
		}
		return false;
	}
}
