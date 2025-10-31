package com.mathyas.apirest.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.mathyas.apirest.dto.role.RoleDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor //esto es para que el constructor por defecto sea visible
@AllArgsConstructor//esto es para que el constructor con todos los parametros sea visible es decir que todos los atributos sean visibles
public class UserResponse {

    public long id;
    public String name;
    public String lastName;
    public String email;
    public String phone;
    public String image;

    @JsonProperty("notification_token")//esto es para que el nombre de la propiedad en el json sea notification_token
    public String notificationToken;

    List<RoleDTO>Roles;
}
