package com.mathyas.apirest.dto.user;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
@Data //esto es para que lombok genere los getters y setters
//esto es el dto que se usa para actualizar un usuario
public class UpdateUserRequest {
    private String name;
    private String lastName;
    private String phone;
    private MultipartFile file;
}
