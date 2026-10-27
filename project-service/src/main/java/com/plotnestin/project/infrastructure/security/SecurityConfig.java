package com.plotnestin.project.infrastructure.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // REST API hai, isliye CSRF ki zarurat nahi
                .csrf(csrf -> csrf.disable())

                // JWT stateless hota hai, server session nahi rakhta
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/actuator/health", "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**")
                        .permitAll()
                        // Projects aur testimonials sab dekh sakte hain
                        .requestMatchers(HttpMethod.GET, "/api/projects/**", "/api/testimonials/**").permitAll()
                        // Sirf admin
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        // Baaki sab ke liye login zaroori (jaise /api/me/favorites)
                        .anyRequest().authenticated())

                // Bina login: 401. Role ki ijazat nahi: 403. Dono JSON mein.
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint((request, response, authException) ->
                                ErrorResponseWriter.write(response, 401, "Please log in"))
                        .accessDeniedHandler((request, response, accessDeniedException) ->
                                ErrorResponseWriter.write(response, 403, "You do not have permission to do this")))

                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // Is service mein login nahi hota (login auth-service mein hota hai).
    // Ye bean Spring Boot ko "default user + generated password" banane se rokta hai.
    @Bean
    public AuthenticationManager authenticationManager() {
        return authentication -> {
            throw new AuthenticationServiceException("Login is only available in auth-service");
        };
    }
}
