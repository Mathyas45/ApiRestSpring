package com.mathyas.apirest.repositories;

import com.mathyas.apirest.models.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherRepository extends JpaRepository <Teacher, Long> {
    boolean existsByEmail(String email);//Verifica si existe un email con el nombre proporcionado

    //buscar teacher por email pero con distinto id para actualizar
    boolean existsByEmailAndIdNot(String email, Long id);

    List<Teacher> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName); //buscar por nombre o apellido ignorando mayusculas y minusculas

    List<Teacher> findByFirstNameContainingIgnoreCase(String firstName);//buscar por nombre ignorando mayusculas y minusculas
    List<Teacher> findByLastNameContainingIgnoreCase(String lastName);//buscar por apellido ignorando mayusculas y minusculas
    List<Teacher> findByFirstNameContainingIgnoreCaseAndLastNameContainingIgnoreCase(String firstName, String lastName);//buscar por nombre y apellido ignorando mayusculas y minusculas



}
