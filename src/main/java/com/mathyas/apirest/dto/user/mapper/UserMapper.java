package com.mathyas.apirest.dto.user.mapper;

import com.mathyas.apirest.config.APIConfig;
import com.mathyas.apirest.dto.role.RoleDTO;
import com.mathyas.apirest.dto.user.UserResponse;
import com.mathyas.apirest.models.Role;
import com.mathyas.apirest.models.User;
import org.springframework.stereotype.Component;

import java.util.List;


//lo que hace esta clase es mapear el User y la lista de roles a un UserResponse}
@Component //indica que es un componente de spring que puede ser inyectado en otras clases
public class UserMapper {

    public UserResponse toCreateUserResponse(User user, List<Role> roles) {

        List<RoleDTO> roleDTOS = roles.stream().map(role -> new RoleDTO(role.getId(), role.getName(), role.getImage(),role.getRoute())).toList();//convierte la lista de roles en una lista de roleDTO

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setImage(user.getImage());
        response.setNotificationToken(user.getNotificationToken());
        response.setRoles(roleDTOS); //setea los roles en el response es decir los roles del usuario logueado

        if(user.getImage() == null) {
            String imageUrl = APIConfig.BASE_URL + user.getImage();
            response.setImage(imageUrl);
        }
        return response;
    }
}
