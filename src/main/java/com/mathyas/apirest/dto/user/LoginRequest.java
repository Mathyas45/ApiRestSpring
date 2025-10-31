package com.mathyas.apirest.dto.user;

import lombok.Data;

@Data // Genera automáticamente getters, setters, toString, equals y hashCode
public class LoginRequest {
    private String email;
    private String password;

}
