package com.mathyas.apirest.models.id;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Data //genera los getters y setters
@Embeddable //indica que es una clave compuesta que es la union de dos claves primarias
@NoArgsConstructor//genera el constructor sin argumentos que sirve para inicializar los atributos
@AllArgsConstructor//genera el constructor con todos los argumentos que sirve para inicializar los atributos
public class UserRoleId implements Serializable {

    @Column(name = "id_user")
    private Long userId;

    @Column(name = "id_rol")
    private String roleId;


    //esta parte sirve para que la clave compuesta sea unica es decir que no se repita
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserRoleId)) return false;
        UserRoleId userRoleId = (UserRoleId) o;
        return Objects.equals(userId, userRoleId.userId) && Objects.equals(roleId, userRoleId.roleId);
    }

    //esta parte sirve que la clave compuesta sea unica es decir que no se repita
    @Override
    public int hashCode() {
        return Objects.hash(userId, roleId);
    }

}
