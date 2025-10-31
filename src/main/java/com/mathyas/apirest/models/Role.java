package com.mathyas.apirest.models;

import com.mathyas.apirest.models.id.UserRoleId;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Data
@Entity
@Table(name = "roles")
public class Role {

    @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(length = 50, nullable = false, unique = true)
    private String name;


    @Column(length = 255, nullable = false)
    private String image;

    @Column(length = 255, nullable = false)
    private String route;

    @Column(name="created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name="updated_at", nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();


    //relacion muchos a muchos con users
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserHasRoles> userHasRoles = new HashSet<>();


    public Role() {
    }


    @PreUpdate
        public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }


}
