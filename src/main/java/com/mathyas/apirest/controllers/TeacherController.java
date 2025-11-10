package com.mathyas.apirest.controllers;

import com.mathyas.apirest.dto.Teacher.TeacherRequest;
import com.mathyas.apirest.dto.Teacher.TeacherResponse;
import com.mathyas.apirest.services.TeacherService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    // Inyección por constructor (mejor práctica)
    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping("/create")
    public ResponseEntity<TeacherResponse> create(@Valid @RequestBody TeacherRequest request) {
        // @Valid activa las validaciones del DTO automáticamente
        // GlobalExceptionHandler maneja los errores, no necesitamos try/catch
        TeacherResponse teacher = teacherService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(teacher);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponse> findById(@PathVariable Long id){
        TeacherResponse response = teacherService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<TeacherResponse>> findAll(@RequestParam(required = false) String query) {
        List<TeacherResponse> response = teacherService.findAll(query);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<TeacherResponse> update(@PathVariable Long id, @Valid @RequestBody TeacherRequest request){
        TeacherResponse response = teacherService.update(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id){
        teacherService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Teacher eliminado exitosamente"));
    }
}
