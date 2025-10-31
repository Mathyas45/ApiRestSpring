package com.mathyas.apirest.config;

import com.mathyas.apirest.services.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
//clase que configura la seguridad de la aplicacion
//aqui se definen las rutas que requieren autenticacion y las que no
//se deshabilita el csrf porque no se usa en las api rest
//se habilita la autenticacion basica para las rutas que requieren autenticacion
//se permite el acceso a las rutas /auth/** sin autenticacion
public class SecurityConfig {

    private final JwtAutenticationFilter jwtFilter; //filtro que se encarga de validar el token jwt
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint; //clase que maneja las respuestas de error de autenticacion para solicitudes no autorizadas
    private final CustomAccessDeniedHandler customAccessDeniedHandler; //clase que maneja las respuestas de error de autorizacion para solicitudes no autorizadas

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth.requestMatchers( "/auth/**", "/uploads/**", "/teachers/**", "/subjects/**").permitAll()//permitir el acceso a las rutas /auth/** sin autenticacion y a la carpeta uploads para las imagenes
            .anyRequest().authenticated()
            )
            .exceptionHandling(exceptions -> exceptions.authenticationEntryPoint(jwtAuthenticationEntryPoint)// maneja las respuestas de error de autenticacion para solicitudes no autorizadas
            .accessDeniedHandler(customAccessDeniedHandler))// maneja las respuestas de error de autorizacion para solicitudes no autorizadas
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS//no se crea sesion
            )).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }
}
