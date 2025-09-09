package com.infy.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	public static final String ADMIN = "ADMIN";
	public static final String USER = "USER";
	public static final String PATTERN = "movies/**";

	// authentication
	@Bean
	public InMemoryUserDetailsManager userDetailsService() {

		UserDetails user = User.withUsername("admin").password(passwordEncoder().encode("admin123"))
				.roles(SecurityConfig.ADMIN).build();

		UserDetails admin = User.withUsername("aham").password(passwordEncoder().encode("aham123"))
				.roles(SecurityConfig.USER).build();

		return new InMemoryUserDetailsManager(user, admin);

	}

	// authorization

	@Bean
	@SuppressWarnings({ "squid:S5122" })
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.httpBasic(Customizer.withDefaults())
				.authorizeHttpRequests(authorize -> authorize.requestMatchers(HttpMethod.GET, SecurityConfig.PATTERN)
						.permitAll().requestMatchers(HttpMethod.PUT, SecurityConfig.PATTERN)
						.hasAnyRole(SecurityConfig.ADMIN, SecurityConfig.USER)
						.requestMatchers(HttpMethod.POST, SecurityConfig.PATTERN).hasRole(SecurityConfig.ADMIN)
						.requestMatchers(HttpMethod.DELETE, SecurityConfig.PATTERN).hasRole(SecurityConfig.ADMIN)
						.anyRequest().authenticated());
		http.csrf(AbstractHttpConfigurer::disable);
		http.cors(cors -> cors.configurationSource(request -> {
			CorsConfiguration config = new CorsConfiguration().applyPermitDefaultValues();
			config.addAllowedMethod(HttpMethod.PUT);//
			config.addAllowedMethod(HttpMethod.DELETE);
			return config;
		}));
		return http.build();

	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}
