//package com.bluepal.service;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.bluepal.config.JwtProvider;
//import com.bluepal.dto.AuthResponse;
//import com.bluepal.dto.LoginRequest;
//import com.bluepal.dto.RegisterRequest;
//import com.bluepal.model.User;
//import com.bluepal.repository.UserRepository;
//
//import io.jsonwebtoken.Claims;
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class AuthService {
//
////    @Autowired
////    private UserRepository userRepository;
////
////    @Autowired
////    private PasswordEncoder passwordEncoder;
////
////    @Autowired
////    private JwtProvider jwtProvider; // should match the service name you created
////  
////    @Autowired
////    private AuthenticationManager authenticationManager;
////    
////   
////    public AuthResponse register(RegisterRequest request) {
////        // Check if user already exists
////        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
////            throw new RuntimeException("User already exists with email: " + request.getEmail());
////        }
////
////        User user = new User();
////        user.setEmail(request.getEmail());
////        user.setPassword(passwordEncoder.encode(request.getPassword()));
////        user.setFullName(request.getFullName());
////        user.setRole(request.getRole());
////
////        userRepository.save(user);
////
////        // Use Spring Authentication object to generate token
////        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user.getEmail(), request.getPassword());
////        String token = jwtProvider.generateToken(authentication); // from JwtService
////        return new AuthResponse(token);
////    }
////
////    public AuthResponse login(LoginRequest request) {
////        Authentication authentication = authenticationManager.authenticate(
////                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
////        );
////
////        String token = jwtProvider.generateToken(authentication); // from JwtService
////        return new AuthResponse(token);
////    }
//	
//
//	
//}