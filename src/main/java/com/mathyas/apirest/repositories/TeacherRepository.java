package com.mathyas.apirest.repositories;

import com.mathyas.apirest.models.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository <Teacher, Long> {
    boolean existsByEmail(String email);//Verifica si existe un email con el nombre proporcionado

    //buscar teacher por email pero con distinto id para actualizar
    boolean existsByEmailAndIdNot(String email, Long id);

    //verificar si existe un teacher por id y devolver el teacher
    Teacher findById(long id);



}
