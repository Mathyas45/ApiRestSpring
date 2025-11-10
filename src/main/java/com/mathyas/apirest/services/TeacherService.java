package com.mathyas.apirest.services;

import com.mathyas.apirest.dto.Teacher.TeacherRequest;
import com.mathyas.apirest.dto.Teacher.TeacherResponse;
import com.mathyas.apirest.exceptions.ConflictException;
import com.mathyas.apirest.exceptions.ResourceNotFoundException;
import com.mathyas.apirest.dto.Teacher.mappers.TeacherMapper;
import com.mathyas.apirest.models.Teacher;
import com.mathyas.apirest.repositories.TeacherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class TeacherService {

//    private static final Logger log = LoggerFactory.getLogger(TeacherService.class); // Logger para la clase, sirve para registrar eventos importantes en la aplicación

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    // Inyección por constructor (mejor práctica)
    public TeacherService(TeacherRepository teacherRepository, TeacherMapper teacherMapper) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
    }

    @Transactional
    public TeacherResponse create(TeacherRequest request){
        // Validación de negocio: email único
        if(teacherRepository.existsByEmail(request.getEmail())){
            throw new ConflictException("El email ya existe");
        }
        // Convertir request a entidad usando el mapper, esto sirve para evitar codigo repetitivo
        Teacher teacher = teacherMapper.toEntity(request);

        // Guardar en base de datos
        Teacher savedTeacher = teacherRepository.save(teacher);
//        log.info("Teacher creado con ID: {}", savedTeacher.getId());
//         Convertir entidad aaa response usando el mapper
        return teacherMapper.toResponse(savedTeacher);
    }

    @Transactional(readOnly = true)
    public TeacherResponse findById(Long id){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher no encontrado con ID: " + id));

        return teacherMapper.toResponse(teacher);
    }

    @Transactional(readOnly = true)
    public List<TeacherResponse> findAll(String query) {
        List<Teacher> teachers;

        if (query != null && !query.isBlank()) {
            // Buscar en ambos campos (nombre y apellido)
            teachers = teacherRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(query, query);
        } else {
            // Si no hay query, devolver todos los registros
            teachers = teacherRepository.findAll();
        }

        return teachers.stream()
                .map(teacherMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public TeacherResponse update(Long id, TeacherRequest request) {
        // Buscar el teacher existente
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher no encontrado con ID: " + id));

        // Validar que el email no esté duplicado (excepto para este mismo teacher)
        if(teacherRepository.existsByEmailAndIdNot(request.getEmail(), id)){
            throw new ConflictException("El email ya existe");
        }

        // Actualizar entidad usando el mapper
        teacherMapper.updateEntity(teacher, request);

        // Guardar cambios
        Teacher updatedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toResponse(updatedTeacher);
    }

    @Transactional
    public void delete(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher no encontrado con ID: " + id));

        teacherRepository.delete(teacher);
    }
}
