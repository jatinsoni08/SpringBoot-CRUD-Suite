package com.example.bookmanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/web/books/add", "/web/books/save", "/web/books/edit/**",
								"/web/books/update/**", "/web/books/delete/**")
						.hasRole("ADMIN").anyRequest().authenticated())
				.oauth2Login(oauth -> oauth.loginPage("/login").defaultSuccessUrl("/web/books", true)
						.userInfoEndpoint(userInfo -> userInfo.userAuthoritiesMapper(authorities -> {
							return java.util.List
									.of(new org.springframework.security.core.authority.SimpleGrantedAuthority(
											"ROLE_GOOGLE"));
						})))
				.formLogin(form -> form.loginPage("/login").defaultSuccessUrl("/web/books", true).permitAll())
				.logout(logout -> logout.logoutUrl("/logout").logoutSuccessUrl("/login?logout")
						.invalidateHttpSession(true).clearAuthentication(true).permitAll());

		return http.build();
	}

	@Bean
	public InMemoryUserDetailsManager userDetailsService() {
		UserDetails admin = User.withDefaultPasswordEncoder().username("jatin").password("12345").roles("ADMIN")
				.build();

		UserDetails user = User.withDefaultPasswordEncoder().username("guest").password("guest123").roles("USER")
				.build();

		return new InMemoryUserDetailsManager(admin, user);
	}
}