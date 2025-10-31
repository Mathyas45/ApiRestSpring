package com.mathyas.apirest.dto.Subject;

import com.mathyas.apirest.dto.Teacher.TeacherResponse;
import com.mathyas.apirest.models.Teacher;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data // Genera automáticamente getters, setters, toString, equals y hashCode
@NoArgsConstructor //esto es para que el constructor por defecto sea visible
@AllArgsConstructor// esto es para que el constructor con todos los parametros sea visible es decir que todos los atributos sean visibles
public class SubjectResponse {
    public long id;
    public String name;
    public String code;
    public String description;
    public Integer credits;
    public Integer hoursPerWeek;
    public Integer semester;
    private TeacherResponse teacher;


}
