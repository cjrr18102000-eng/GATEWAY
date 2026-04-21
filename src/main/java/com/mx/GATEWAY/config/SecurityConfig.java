package com.mx.GATEWAY.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .cors(Customizer.withDefaults())
            .csrf(csrf -> csrf.disable())

            .authorizeHttpRequests(auth -> {

                // PUBLICO
                auth.requestMatchers("/usuarios/**").permitAll();

                // CORS PREFLIGHT
                auth.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll();

                // LECTURA (ver)
                auth.requestMatchers(HttpMethod.GET,
                        "/habitaciones/**",
                        "/huesped/**",
                        "/reservacion/**"
                ).hasAnyRole("USER", "ADMIN");

                // CREAR (guardar) → USER Y ADMIN
                auth.requestMatchers(HttpMethod.POST,
                        "/habitaciones/**",
                        "/huesped/**",
                        "/reservacion/**"
                ).hasAnyRole("USER", "ADMIN");

                // EDITAR → SOLO ADMIN
                auth.requestMatchers(HttpMethod.PUT,
                        "/habitaciones/**",
                        "/huesped/**",
                        "/reservacion/**"
                ).hasRole("ADMIN");

                // ELIMINAR → SOLO ADMIN
                auth.requestMatchers(HttpMethod.DELETE,
                        "/habitaciones/**",
                        "/huesped/**",
                        "/reservacion/**"
                ).hasRole("ADMIN");

                // TODO LO DEMÁS
                auth.anyRequest().authenticated();
            })

            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}