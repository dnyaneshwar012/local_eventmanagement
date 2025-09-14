package com.bluepal.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bluepal.model.User;
import com.bluepal.repository.UserRepository;
import com.bluepal.service.JWTService;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(path="/api")
@CrossOrigin(origins = "http://localhost:3000")
@AllArgsConstructor
@Slf4j
@NoArgsConstructor
public class AuthController {
	
	@Autowired
	//private AuthService authService;
	private JWTService  jwtService;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private AuthenticationManager authenticationManager;
	ObjectMapper mapper=new ObjectMapper();
	//private static Logger logger =LoggerFactory.getLogger(AuthController.class);
	
//	@PostMapping("/register")
//	public ResponseEntity<AuthResponse> userRegister(@RequestBody RegisterRequest registerRequest)
//	{
//		log.info("data is coming here :=====>"+ registerRequest);
//		return ResponseEntity.ok(jwtService.register(registerRequest));
//	}
//
//	@PostMapping("/login")
//	public ResponseEntity<AuthResponse> Login(@RequestBody LoginRequest request)
//	{
//		log.info("data is coming here :=====>"+ request);
//		return ResponseEntity.ok(authService.login(request));
//	}
//	public ResponseEntity<User> registerUser(@RequestBody User user) {
//	    user.setPassword(passwordEncoder.encode(user.getPassword())); // Set encoded password
//	    User savedUser = userRepository.save(user);
//	    String token = jwtService.generateToken(savedUser.getEmail()); // or username
//	    Map<String, Object> response = new HashMap<>();
//	    response.put("user", savedUser);
//	    response.put("token", token);
//	    return new ResponseEntity<>(savedUser, HttpStatus.CREATED);
//	}
	
	@PostMapping("/register")
	 public ResponseEntity<Map<String, Object>> registerUser(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);

        // ✅ this should not be null, else your jwtService is not injected
        String token = jwtService.generateToken(savedUser.getEmail()); // or savedUser.getUsername()

        Map<String, Object> response = new HashMap<>();
//        response.put("user", savedUser);
        response.put("user", savedUser);
        response.put("token", token);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
        
    }

//	@PostMapping("/login")
//	public ResponseEntity<String> login(@RequestBody User user) {
//	    UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
//	    try {
//	        Authentication authenticate = authenticationManager.authenticate(token);
//	        if (authenticate.isAuthenticated()) {
//	            String jwtToken = jwtService.generateToken(user.getEmail());
//	            return new ResponseEntity<>("Login Successfully", HttpStatus.OK); // return JWT token
//	        }
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	    return new ResponseEntity<>("Bad Credentials", HttpStatus.FORBIDDEN); // return message
//	}

	
	
	
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> login(@RequestBody User user) {
		
	    UsernamePasswordAuthenticationToken authToken =
	        new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());

	    try {
	        Authentication authentication = authenticationManager.authenticate(authToken);
	        if (authentication.isAuthenticated()) {
	            User loggedInUser = userRepository.findByEmail(user.getEmail());

	            String jwtToken = jwtService.generateToken(user.getEmail());

	            Map<String, Object> response = new HashMap<>();
	            response.put("user", loggedInUser);
	            response.put("token", jwtToken);

	            return new ResponseEntity<>(response, HttpStatus.OK);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return new ResponseEntity<>(Map.of("message", "Bad Credentials"), HttpStatus.FORBIDDEN);
	}

	
	
	

}
