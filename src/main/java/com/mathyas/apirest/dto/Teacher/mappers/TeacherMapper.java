package com.mathyas.apirest.dto.Teacher.mappers;

import com.mathyas.apirest.dto.Teacher.TeacherRequest;
import com.mathyas.apirest.dto.Teacher.TeacherResponse;
import com.mathyas.apirest.models.Teacher;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre entidad Teacher y sus DTOs
 * Esto evita código repetitivo en el servicio
 */
@Component
public class TeacherMapper {

    /**
     * Convierte una entidad Teacher a TeacherResponse (para devolver al cliente)
     */
    public TeacherResponse toResponse(Teacher teacher) {
        TeacherResponse response = new TeacherResponse();
        response.setId(teacher.getId());
        response.setFirstName(teacher.getFirstName());
        response.setLastName(teacher.getLastName());
        response.setEmail(teacher.getEmail());
        response.setPhone(teacher.getPhone());
        response.setSpecialization(teacher.getSpecialization());
        response.setYearsOfExperience(teacher.getYearsOfExperience());
        response.setSalary(teacher.getSalary());
        return response;
    }

    /**
     * Convierte un TeacherRequest a entidad Teacher (para crear)
     * NO asignamos createdAt ni updatedAt porque Hibernate los maneja automáticamente con @CreationTimestamp y @UpdateTimestamp
        // NO establecemos createdAt ni updatedAt, Hibernate lo hace automáticamente
     * NO tocamos createdAt (se mantiene) ni updatedAt (Hibernate lo actualiza automáticamente)
        // NO tocamos createdAt (permanece igual) ni updatedAt (Hibernate lo actualiza solo)
        */
    public Teacher toEntity(TeacherRequest request) {
        Teacher teacher = new Teacher();
        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setPhone(request.getPhone());
        teacher.setSpecialization(request.getSpecialization());
        teacher.setYearsOfExperience(request.getYearsOfExperience());
        teacher.setSalary(request.getSalary());
        teacher.setCreatedAt(java.time.LocalDateTime.now()); // Establece la fecha de creación actual
        teacher.setStatus(true); // Por defecto activo
        return teacher;
    }

    /**
     * Actualiza una entidad Teacher existente con datos del TeacherRequest
     */
    public void updateEntity(Teacher teacher, TeacherRequest request) {
        teacher.setFirstName(request.getFirstName());
        teacher.setLastName(request.getLastName());
        teacher.setEmail(request.getEmail());
        teacher.setPhone(request.getPhone());
        teacher.setSpecialization(request.getSpecialization());
        teacher.setYearsOfExperience(request.getYearsOfExperience());
        teacher.setSalary(request.getSalary());
    }
}

