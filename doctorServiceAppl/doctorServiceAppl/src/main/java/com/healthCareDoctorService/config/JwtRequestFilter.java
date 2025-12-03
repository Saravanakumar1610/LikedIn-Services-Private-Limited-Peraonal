package com.healthCareDoctorService.config;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.loginService.configuration.JwtUtil;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtRequestFilter extends OncePerRequestFilter {

	@Autowired
	public JwtUtil jwtUtil;
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		 String header = request.getHeader("Authorization");
	        if (header != null && header.startsWith("Bearer ")) {
	            String token = header.substring(7);
	            try {
	                Claims claims = jwtUtil.extractClaims(token);
	                String role = claims.get("role", String.class);

	                UsernamePasswordAuthenticationToken auth =
	                    new UsernamePasswordAuthenticationToken(claims.getSubject(), null,
	                        List.of(new SimpleGrantedAuthority(role)));

	                SecurityContextHolder.getContext().setAuthentication(auth);
	            } catch (Exception e) {
	                throw new RuntimeException("Invalid token");
	            }
	        }
	        filterChain.doFilter(request, response);
	    }

		
	}


