package org.example.natdiskbackend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * anyRequest().permitAll() : no login needed, for now
 * crf.disable() : turns off the protection that blocks POSTs from other origins
 * This is a temporary solution to make a POST call in Postman possible,
 * please change the setup as needed.
 */
@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // TODO: revisit with login (NAT-21)
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll()); // TODO: lock admin endpoints
        return http.build();
    }
}
