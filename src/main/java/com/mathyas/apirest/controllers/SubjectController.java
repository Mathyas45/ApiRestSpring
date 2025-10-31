package com.mathyas.apirest.controllers;

import com.mathyas.apirest.dto.Subject.SubjectRequest;
import com.mathyas.apirest.dto.Subject.SubjectResponse;
import com.mathyas.apirest.services.SubjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService subjectService;

    public SubjectController(SubjectService subjectService) {
        this.subjectService = subjectService;
    }

    @PostMapping("/register")
    public ResponseEntity<SubjectResponse> create(@Valid @RequestBody SubjectRequest request) {
        SubjectResponse subject = subjectService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(subject);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubjectResponse> findById(@PathVariable Long id) {
        SubjectResponse response = subjectService.findById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    public ResponseEntity<List<SubjectResponse>> findAll() {
        java.util.List<SubjectResponse> response = subjectService.findAll();
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<SubjectResponse> update(@PathVariable Long id, @Valid @RequestBody SubjectRequest request) {
        SubjectResponse response = subjectService.update(id, request);
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id){ //map es para devolver un json con un mensaje
        subjectService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Asignatura eliminada exitosamente" , "codigo", "202"));//map.off crea un mapa inmutable con una sola entrada es decir una clave y un valor
    }
}
