package com.dev.hexagonal_commerce_system.infrastructure.adapters.config;


import com.dev.hexagonal_commerce_system.domain.model.User;
import com.dev.hexagonal_commerce_system.domain.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@RequiredArgsConstructor
public class SecurityConfiguration {

	private final UserService userService;

	@Configuration
	@Order(1)
	public static class AdminConfigurationAdapter {

		@Bean
		SecurityFilterChain adminFilterChain(HttpSecurity http) throws Exception {
			http.csrf(csrf -> csrf.disable()) // <-- THÊM DÒNG NÀY ĐỂ TẮT CSRF
					.securityMatcher("/admin/**")
					.authorizeHttpRequests(auth -> auth
							.requestMatchers("/admin/login").permitAll()
							.requestMatchers("/admin/**").hasRole("ADMIN")
					)
					.formLogin(login -> login
							.loginPage("/admin/login")
							.loginProcessingUrl("/admin/loginvalidate")
							.defaultSuccessUrl("/admin/Dashboard", true)
					)
					.logout(logout -> logout
							.logoutUrl("/admin/logout")
							.logoutSuccessUrl("/admin/login")
					);

			return http.build();
		}
	}

	@Configuration
	@Order(2)
	public static class UserConfigurationAdapter {

		@Bean
		SecurityFilterChain userFilterChain(HttpSecurity http) throws Exception {
			http.csrf(csrf -> csrf.disable()) // <-- THÊM DÒNG NÀY ĐỂ TẮT CSRF
					.authorizeHttpRequests(auth -> auth
							.requestMatchers("/", "/login", "/register", "/newuserregister", "/views/**", "/403").permitAll()
							.requestMatchers("/**").hasRole("USER")
					)
					.formLogin(login -> login
							.loginPage("/login")
							.loginProcessingUrl("/userloginvalidate")
							.defaultSuccessUrl("/", true)
					)
					.logout(logout -> logout
							.logoutUrl("/logout")
							.logoutSuccessUrl("/login")
					);

			return http.build();
		}
	}

	@Bean
	UserDetailsService userDetailsService() {
		return username -> {
			User user = userService.getUserByUsername(username);
			if (user == null) {
				throw new UsernameNotFoundException("User with username " + username + " not found.");
			}
			String role = "ROLE_ADMIN".equals(user.getRole()) ? "ADMIN" : "USER";

			return org.springframework.security.core.userdetails.User
					.withUsername(username)
					.password(user.getPassword())
					.roles(role)
					.build();
		};
	}
}
