package com.mathyas.apirest.dto.Subject.mapper;

import com.mathyas.apirest.dto.Subject.SubjectRequest;
import com.mathyas.apirest.dto.Subject.SubjectResponse;
import com.mathyas.apirest.dto.Teacher.mappers.TeacherMapper;
import com.mathyas.apirest.models.Subject;
    import org.springframework.stereotype.Component;

@Component
public class SubjectMapper
{
    private final TeacherMapper teacherMapper;

    public SubjectMapper(TeacherMapper teacherMapper) {
        this.teacherMapper = teacherMapper;
    }

    //aca lo que se hace es convertir el request en una entidad Subject usando el mapper
    public Subject toEntity(SubjectRequest request) {
        Subject subject = new Subject();
        subject.setName(request.getName());
        subject.setCode(request.getCode());
        subject.setDescription(request.getDescription());
        subject.setCredits(request.getCredits());
        subject.setHoursPerWeek(request.getHoursPerWeek());
        subject.setSemester(request.getSemester());
        subject.setStatus(true); // Por defecto activo
        subject.setStatus(request.getStatus() != null ? request.getStatus() : true);
        return subject;
    }
    // Convierte una entidad Subject a SubjectResponse (para devolver al cliente)
    public SubjectResponse toResponse(Subject subject) {

        SubjectResponse response = new SubjectResponse();
        response.setId(subject.getId());
        response.setName(subject.getName());
        response.setCode(subject.getCode());
        response.setDescription(subject.getDescription());
        response.setCredits(subject.getCredits());
        response.setHoursPerWeek(subject.getHoursPerWeek());
        response.setSemester(subject.getSemester());

        if (subject.getTeacher() != null) {
            response.setTeacher(teacherMapper.toResponse(subject.getTeacher()));
        }
        return response;
    }
    public void updateEntity(Subject subject, SubjectRequest request) {
        subject.setName(request.getName());
        subject.setCode(request.getCode());
        subject.setDescription(request.getDescription());
        subject.setCredits(request.getCredits());
        subject.setHoursPerWeek(request.getHoursPerWeek());
        subject.setSemester(request.getSemester());
        if (request.getStatus() != null) {
            subject.setStatus(request.getStatus());
        }
    }


}
