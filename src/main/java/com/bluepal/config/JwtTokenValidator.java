package com.bluepal.config;

import java.io.IOException;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.bluepal.service.JWTService;
import com.bluepal.service.UserService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtTokenValidator extends OncePerRequestFilter {

	@Autowired
	private JWTService jwtService;
	@Autowired
	private UserService userService;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
	throws ServletException, IOException {
	String token=null;
	String username=null;
	//check authorization header
	String authheader = request.getHeader("Authorization");
	//if header present,retrieve bearer token
	if(authheader!=null &&authheader.startsWith("Bearer")) {
	token = authheader.substring(7);
	username = jwtService.extractUsername(token);
	}
	//validate the token
	//update security context,if token is valid..
	if(username!=null &&SecurityContextHolder.getContext().getAuthentication()==null){
	UserDetails userDetail = userService.loadUserByUsername(username);
	if(jwtService.validateToken(token, userDetail)) {
	UsernamePasswordAuthenticationToken authToken=new  UsernamePasswordAuthenticationToken(userDetail,null,userDetail.getAuthorities());
	authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
	SecurityContextHolder.getContext().setAuthentication(authToken);
	}
	}
	
	filterChain.doFilter(request, response);
	}
}