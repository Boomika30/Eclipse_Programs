package com.main;

import java.io.IOException;
import java.util.Collections;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
	        throws ServletException, IOException {

	    String path = request.getRequestURI();
	    System.out.println("Path: " + path);

	    if (path.equals("/messages") || path.equals("/insertUser") || path.equals("/loginUser") || path.startsWith("/auth")) {
	        filterChain.doFilter(request, response);
	        return;
	    }

	    String authHeader = request.getHeader("Authorization");
	    System.out.println("authHeader: " + authHeader);

	    // Bearer is a type of authentication scheme
	    if (authHeader != null && authHeader.startsWith("Bearer ")) {
	    	// removing the bearer word and get the token only - 7 characters including space
	        String token = authHeader.substring(7);
	        System.out.println("Token: " + token);

	        if (JwtUtil.validateToken(token)) {
	            String username = JwtUtil.extractUsename(token);
	            String role = JwtUtil.extractRole(token);
	            System.out.println("Role: " + role);

	            UsernamePasswordAuthenticationToken authentication =
	                    new UsernamePasswordAuthenticationToken(
	                            username,
	                            null,
	                            Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role))
	                    );

	            SecurityContextHolder.getContext().setAuthentication(authentication);
	        }
	    }

	    filterChain.doFilter(request, response);
	}
}
