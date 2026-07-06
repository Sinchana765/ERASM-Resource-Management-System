package com.demo.erasm_project.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private CustomerUserDetailsService customerUserDetailsService;

	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain)
			throws ServletException, IOException {

		String header = request.getHeader("Authorization");

		String username = null;
		String token = null;

		if (header != null && header.startsWith("Bearer ")) {

			token = header.substring(7);

			try {
				username = jwtUtil.extractUsername(token);
			} catch (Exception e) {
				System.out.println("Invalid or expired JWT token");
			}
		}

		if (username != null
				&& SecurityContextHolder.getContext()
						.getAuthentication() == null) {

			UserDetails userDetails =
					customerUserDetailsService
							.loadUserByUsername(username);

			if (jwtUtil.validateToken(
					token,
					userDetails.getUsername())) {

				UsernamePasswordAuthenticationToken authentication =
						new UsernamePasswordAuthenticationToken(
								userDetails,
								null,
								userDetails.getAuthorities());

				authentication.setDetails(
						new WebAuthenticationDetailsSource()
								.buildDetails(request));

				SecurityContextHolder.getContext()
						.setAuthentication(authentication);
			}
		}

		filterChain.doFilter(request, response);
	}
}