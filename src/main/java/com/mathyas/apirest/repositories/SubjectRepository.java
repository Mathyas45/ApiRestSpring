package com.mathyas.apirest.repositories;

import com.mathyas.apirest.models.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository  extends JpaRepository<Subject, Long> { // Extiende JpaRepository para proporcionar operaciones CRUD para la entidad Subject

    boolean existsByCode(String code); // Verifica si existe una asignatura con el código proporcionado


}
