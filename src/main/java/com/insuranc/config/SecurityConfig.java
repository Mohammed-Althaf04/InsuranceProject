package com.insuranc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

                // Swagger open access
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()

                // CLAIM APPROVE / REJECT (ADMIN ONLY)
                .requestMatchers(HttpMethod.PUT, "/claims/*/approve").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/claims/*/reject").hasRole("ADMIN")

                // CLAIM VIEW (ALL ROLES)
                .requestMatchers("/claims/**").hasAnyRole("ADMIN", "AGENT", "CUSTOMER")

                // CUSTOMER / POLICY / PAYMENT (ADMIN + AGENT)
                .requestMatchers("/customers/**", "/policies/**", "/payments/**")
                .hasAnyRole("ADMIN", "AGENT")

                // everything else secured
                .anyRequest().authenticated()
            )
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}