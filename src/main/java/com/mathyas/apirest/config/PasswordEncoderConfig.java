package com.mathyas.apirest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordEncoderConfig {

    @Bean //un bean es un objeto que se mantiene en memoria
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
