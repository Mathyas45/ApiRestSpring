package com.mathyas.apirest.services;

import com.mathyas.apirest.dto.Subject.SubjectRequest;
import com.mathyas.apirest.dto.Subject.SubjectResponse;
import com.mathyas.apirest.dto.Subject.mapper.SubjectMapper;
import com.mathyas.apirest.exceptions.ConflictException;
import com.mathyas.apirest.models.Subject;
import com.mathyas.apirest.models.Teacher;
import com.mathyas.apirest.repositories.SubjectRepository;
import com.mathyas.apirest.repositories.TeacherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubjectService {
    private final SubjectRepository subjectRepository;
    private final SubjectMapper subjectMapper;
    private final TeacherRepository teacherRepository;

    public SubjectService(SubjectRepository subjectRepository, SubjectMapper subjectMapper, TeacherRepository TeacherRepository) {
        this.subjectRepository = subjectRepository;
        this.subjectMapper = subjectMapper;
        this.teacherRepository = TeacherRepository;
    }

    @Transactional
    public SubjectResponse create(SubjectRequest request){ //metodo para crear una asignatura
        if(subjectRepository.existsByCode(request.getCode())){
            throw new ConflictException("El código de la asignatura ya existe");
        }
        Subject subject = subjectMapper.toEntity(request);//aca lo que se hace es convertir el request en una entidad Subject usando el mapper

        // 👉 Buscar el profesor con el idddd recibido
        var teacher = teacherRepository.findById(request.getTeacher_id())
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado"));

        subject.setTeacher(teacher); // 👈 Asignamos el profesor real

        Subject savedSubject = subjectRepository.save(subject);
        return subjectMapper.toResponse(savedSubject);
    }

    @Transactional(readOnly = true)
    public SubjectResponse findById(Long id){
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada con ID: " + id));

        return subjectMapper.toResponse(subject);
    }
    @Transactional(readOnly = true)
    public java.util.List<SubjectResponse> findAll() {
        java.util.List<Subject> subjects = subjectRepository.findAll();
        return subjects.stream()
                .map(subjectMapper::toResponse) // Usa el mapper en lugar de mapeo manual
                .collect(java.util.stream.Collectors.toList());
    }
    @Transactional
    public SubjectResponse update(Long id, SubjectRequest request) {
        System.out.println("ID recibido para actualizar: " + id);
        System.out.println("datos recibidos para actualizar: " + request);
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada con ID: " + id));

         subjectMapper.updateEntity(subject,request);//aca lo que se hace es convertir el request en una entidad Subject usando el mapper

        if (request.getTeacher_id() != null) {
            Teacher teacher = teacherRepository.findById(request.getTeacher_id())
                    .orElseThrow(() -> new RuntimeException("Profesor no encontrado con ID: " + request.getTeacher_id()));
            subject.setTeacher(teacher);
        }

        // Guardar los cambios
        Subject updatedSubject = subjectRepository.save(subject);

        return subjectMapper.toResponse(updatedSubject);
    }
    @Transactional
    public void delete(Long id) {
        Subject subject = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asignatura no encontrada con ID: " + id));
        subjectRepository.delete(subject);
    }

}
