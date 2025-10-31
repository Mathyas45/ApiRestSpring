package com.mathyas.apirest.repositories;

import com.mathyas.apirest.models.UserHasRoles;
import com.mathyas.apirest.models.id.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserHasRolesRepository extends JpaRepository<UserHasRoles, UserRoleId> {
}
