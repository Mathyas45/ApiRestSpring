package com.mathyas.apirest.dto.user;

import lombok.Data;

@Data // Genera automáticamente getters, setters, toString, equals y hashCode

public class LoginResponse {

    private String token;
    private UserResponse user;


}
