package com.devbaktiyarov.tours_app.config;

import com.devbaktiyarov.tours_app.exception.CustomAccessDeniedHandler;
import com.devbaktiyarov.tours_app.service.security.JwtFilter;

import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.http.HttpMethod.*;

@RequiredArgsConstructor
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final CustomAccessDeniedHandler accessDeniedHandler;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .cors(Customizer.withDefaults())
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(GET,
                                "/v1/api/sign-up",
                                "/v1/api/sign-in",
                                "/v1/api/verify",
                                "/v1/api/exists/**",
                                "/v1/api/refresh",
                                "/v1/api/files/**",
                                "/v1/api/guides/**",
                                "/v1/api/ratings/**",
                                "/v1/api/reviews/**",
                                "/v1/api/tours/**",
                                "/v1/api/bookings/available-dates/**",
                                "/v1/api/otp/**",
                                "/v1/api/qr/mbank",
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html")
                        .permitAll()

                        .requestMatchers(POST,
                                "/v1/api/sign-up",
                                "/v1/api/sign-in",
                                "/v1/api/verify",
                                "/v1/api/refresh",
                                "/v1/api/otp/**",
                                "/v1/api/tours/filter",
                                "/v1/api/contact-requests",
                                "/v1/api/ratings/tours/**",
                                "/v1/api/ratings/guides/**",
                                "/v1/api/password-reset",
                                "/v1/api/password-reset/confirm")
                        .permitAll()

                        .anyRequest().authenticated())
                .exceptionHandling(eh -> eh.accessDeniedHandler(accessDeniedHandler))
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
