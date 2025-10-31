package com.mathyas.apirest.repositories;

import com.mathyas.apirest.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);//Verifica si existe un email con el nombre proporcionado

    Optional<User> findByEmail(String email);//Busca un usuario por su email
}
