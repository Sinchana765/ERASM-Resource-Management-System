package com.demo.erasm_project.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private static final String SECRET =
			"abcdefghijklmnopqrstuvwxyz123456";

	private final SecretKey key =
			Keys.hmacShaKeyFor(SECRET.getBytes());

	public String generateToken(String username) {

		return Jwts.builder()
				.subject(username)
				.issuedAt(new Date())
				.expiration(new Date(
						System.currentTimeMillis() + 1000 * 60 * 60))
				.signWith(key)
				.compact();
	}

	public String extractUsername(String token) {

		return getClaims(token).getSubject();
	}

	public boolean validateToken(String token, String username) {

		return extractUsername(token).equals(username)
				&& !isTokenExpired(token);
	}

	private boolean isTokenExpired(String token) {

		return getClaims(token)
				.getExpiration()
				.before(new Date());
	}

	private Claims getClaims(String token) {

		return Jwts.parser()
				.verifyWith(key)
				.build()
				.parseSignedClaims(token)
				.getPayload();
	}
}