package com.mathyas.apirest.services;

import com.mathyas.apirest.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor // Genera un constructor con los campos finales (final) para inyección de dependencias
public class CustomUserDetailsService implements UserDetailsService {//implements sirve para cargar los detalles del usuario

    private final UserRepository userRepository;

    //inyeccion de dependencias a traves del constructor sirve para inicializar el repositorio
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado con ese correo"));
    }
}
