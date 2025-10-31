package com.mathyas.apirest.repositories;

import com.mathyas.apirest.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoleRepository extends JpaRepository<Role, String> {
    boolean existsByName(String name);//Verifica si existe un rol con el nombre proporcionado

    //busca todos los roles que pertenecen a un usuario
    List<Role> findAllByUserHasRoles_User_Id(Long idUser);

}
