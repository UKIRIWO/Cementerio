package com.agg.cementerio.security;

import java.util.Arrays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/mapas/**").permitAll()
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/ubicacion/provincias/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/cementerios").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/cementerios/gestion/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/agrupaciones/cementerio/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/tipos-agrupacion").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/parcelas/agrupacion/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/mapas/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/concesiones").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "/api/concesiones/mis").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.POST, "/api/difuntos").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.DELETE, "/api/difuntos/**").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "/api/facturacion/servicios/parcela/**").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.POST, "/api/facturacion/facturas").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.POST, "/api/pagos/crear").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.POST, "/api/pagos/confirmar").hasRole("CLIENTE")
                        .requestMatchers(HttpMethod.GET, "/api/gestor/cementerios/**").hasRole("GESTOR")
                        .requestMatchers("/api/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/cementerios/**").hasRole("GESTOR")
                        .requestMatchers("/api/agrupaciones/**").hasRole("GESTOR")
                        .anyRequest().authenticated())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:4200"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type", "Accept"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
