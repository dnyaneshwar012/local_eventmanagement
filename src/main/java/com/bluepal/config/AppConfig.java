package com.bluepal.config;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;

import com.bluepal.service.UserService;




@Configuration
@EnableWebSecurity
public class AppConfig 
{
//	@Bean
//	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
//		//make it state-less
//		http.sessionManagement(
//				management->management.sessionCreationPolicy(
//						SessionCreationPolicy.STATELESS)
//				).authorizeHttpRequests(authorize->authorize 
//						.requestMatchers("/api/registration**").authenticated()
//						.requestMatchers("/api/auth/*/event").permitAll()
//						.anyRequest().permitAll()
//						).addFilterBefore(new JwtTokenValidator(),BasicAuthenticationFilter.class)
//						.csrf(csrf->csrf.disable())
//						.cors(cors->cors.configurationSource(corsConfigurationSource()));
//		return http.build();
//	}
	@Autowired
	private JwtTokenValidator jwtTokenvalidator;
	
	@Autowired
	private UserService   userService;
	@Bean
	public SecurityFilterChain securityConfig(HttpSecurity http) throws Exception {
	    return http
	            .csrf().disable()
	            .cors(cors -> cors.configurationSource(corsConfigurationSource())) // ✅ CORS config plugged in
	            .authorizeHttpRequests()
	                .requestMatchers("/api/register", "/api/login")
	                    .permitAll()
	                .requestMatchers("/api/**")
	                    .authenticated()
	            .and()
	            .sessionManagement()
	                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
	            .and()
	            .authenticationProvider(authProvider())
	            .addFilterBefore(jwtTokenvalidator, UsernamePasswordAuthenticationFilter.class)
	            .build();
	}

	
	
	private CorsConfigurationSource corsConfigurationSource() {
	    return request -> {
	        CorsConfiguration cfg = new CorsConfiguration();

	        // 👇 Replace with the actual origin of your frontend (e.g., React app)
	        cfg.setAllowedOriginPatterns(Collections.singletonList("http://localhost:3000")); 

	        cfg.setAllowedMethods(Collections.singletonList("*"));
	        cfg.setAllowedHeaders(Collections.singletonList("*"));
	        cfg.setAllowCredentials(true);
	        cfg.setExposedHeaders(Collections.singletonList("Authorization"));
	        cfg.setMaxAge(3600L);

	        return cfg;
	    };
	}


	
	@Bean
	PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	 @Bean
	    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	        return config.getAuthenticationManager();
	    }
	 public AuthenticationProvider authProvider() {
		 DaoAuthenticationProvider provider=new DaoAuthenticationProvider();
		 provider.setUserDetailsService(userService);
		 provider.setPasswordEncoder(passwordEncoder());
		 return provider;
		 
	 }
	 
	 

	
//	@Bean
//	RestTemplate restTemplate()
//	{
//		return new RestTemplate(); 
//	}

}