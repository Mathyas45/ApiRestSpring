package com.mathyas.apirest.dto.Subject;

import com.mathyas.apirest.models.Teacher;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data // Genera automáticamente getters, setters, toString, equals y hashCode
public class SubjectRequest {

    @NotBlank(message = "El nombre de la materia es obligatorio")
    @Size(max = 255, message = "El nombre no puede exceder 255 caracteres")
    public String name;

    @NotBlank(message = "El código de la materia es obligatorio")
    @Size(max = 50, message = "El código no puede exceder 50 caracteres")
    public String code;

    @Size(max = 500, message = "La descripción no puede exceder 500 caracteres")
    public String description;

    public Integer credits;

    public Integer hoursPerWeek;

    public Integer semester;

    public Boolean status;

    public Long  teacher_id;



}
