package com.mathyas.apirest.models;

import com.mathyas.apirest.models.id.UserRoleId;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "user_has_roles") // esto es para que la tabla se llame user_has_roles en la base de datos
public class UserHasRoles {


     @EmbeddedId //indica que es una clave compuesta es decir que esta compuesta por dos claves primarias
     private UserRoleId id = new UserRoleId();

     @ManyToOne //Esto es para que la relacion sea muchos a uno
     @MapsId("userId")// Esto es para que la clave compuesta sea unica es decir que no se repita
     @JoinColumn(name = "id_user")// Esto es para que la clave compuesta sea unica es decir que no se repita
     private User user;

     @ManyToOne //Esto es para que la relacion sea muchos a uno
     @MapsId("roleId")// Esto es para que la clave compuesta sea unica es decir que no se repita
     @JoinColumn(name = "id_rol")// Esto es para que la clave compuesta sea unica es decir que no se repitaz
     private Role role;

     public UserHasRoles() {
     }

     public UserHasRoles(User user, Role role) {
         this.user = user;
         this.role = role;
         this.id = new UserRoleId(user.getId(), role.getId());
     }


}
