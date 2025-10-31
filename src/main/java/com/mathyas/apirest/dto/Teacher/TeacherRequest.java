package com.mathyas.apirest.dto.Teacher;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data // Genera automáticamente getters, setters, toString, equals y hashCode
public class TeacherRequest
{
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 255, message = "El nombre no puede exceder 255 caracteres")
    public String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 255, message = "El apellido no puede exceder 255 caracteres")
    public String lastName;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no es válido")
    @Size(max = 255, message = "El email no puede exceder 255 caracteres")
    public String email;

    @NotBlank(message = "El teléfono es obligatorio")
    @Size(min = 9, max = 15, message = "El teléfono debe tener entre 9 y 15 caracteres")
    public String phone;

    @NotBlank(message = "La especialización es obligatoria")
    @Size(max = 100, message = "La especialización no puede exceder 100 caracteres")
    public String specialization;

    @NotNull(message = "Los años de experiencia son obligatorios")
    @Min(value = 0, message = "Los años de experiencia no pueden ser negativos")
    @Max(value = 50, message = "Los años de experiencia no pueden ser mayores a 50")
    public Integer yearsOfExperience;

    @NotNull(message = "El salario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = true, message = "El salario no puede ser negativo")
    public BigDecimal salary;

    public Boolean status;
}
