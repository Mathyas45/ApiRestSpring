package com.mathyas.apirest.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "subjects")
public class Subject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(length = 255, nullable = false, unique = true)
    private String code;

    @Column(length = 500, nullable = true)
    private String description;

    @Column(nullable = false, unique = false, columnDefinition = "INTEGER DEFAULT 1")
    private Integer credits;

    @Column(nullable = false, unique = false, columnDefinition = "INTEGER DEFAULT 1")
    private Integer hoursPerWeek;

    @Column(nullable = false, unique = false)
    private Integer semester;

    @Column( nullable = false, unique = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean status = true; // Valor por defecto en Java

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // Este método se ejecuta automáticamente ANTES de cada UPDATE
    @PreUpdate
    public void onPreUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Relación muchos a uno con Teacher
    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;


}
