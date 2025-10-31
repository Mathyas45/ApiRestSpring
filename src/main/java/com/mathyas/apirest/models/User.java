package com.mathyas.apirest.models;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Data// para generar los metodos get y set
@Entity
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255,nullable = false)
    private String name;

    @Column(length = 255,nullable = false)
    private String lastName;

    @Column(length = 255, nullable = false, unique = true)
    private String email;

    @Column(length = 50,nullable = false)
    private String phone;

    @Column(length = 255 , nullable = true)
    private String image;

    @Column(length = 255 , nullable = true, name="notification_token")
    private String notificationToken;

    @Column(length = 255, nullable = false)
    private String password;


    private LocalDateTime createdAt = LocalDateTime.now();

    private LocalDateTime updatedAt = LocalDateTime.now();

    //relacion muchos a muchos con roles
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserHasRoles> userHasRoles = new HashSet<>();

    public User(){
    }

    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    //Metodos de UserDetails para Spring Security
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    //El siguiente metodo es para que la cuenta no expire
    @Override
    public String getUsername() {
        return this.email;
    }
}
