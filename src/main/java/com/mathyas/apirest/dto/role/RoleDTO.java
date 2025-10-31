package com.mathyas.apirest.dto.role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor //esto es para que el constructor por defecto sea visible
@AllArgsConstructor //esto es para que el constructor con todos los parametros sea visible es decir que todos los atributos sean visibles
public class RoleDTO {

    private String id;
    private String name;
    private String image;
    private String route;
}
