package com.example.springRev.security;

import com.example.springRev.model.SecurityModel;
import com.example.springRev.service.impl.SecurityService_impl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTFilter extends OncePerRequestFilter {
    @Autowired
    SecurityService_impl securityService_impl;
    @Autowired
    JWTutils jwTutils;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        if(request.getServletPath().startsWith("/auth")){
            filterChain.doFilter(request, response);
        }

        String header = request.getHeader("Authorization");
        String token = header.substring(7);
        String email = jwTutils.getEmail(token);
        UserDetails userDetails = securityService_impl.loadUserByUsername(email);
        SecurityModel securityModel = (SecurityModel) userDetails;
        if(jwTutils.validateToken(token) && SecurityContextHolder.getContext().getAuthentication() == null){
            UsernamePasswordAuthenticationToken user = new UsernamePasswordAuthenticationToken(securityModel, securityModel.getPassword(), securityModel.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(user);
        }
        filterChain.doFilter(request, response);
    }
}
