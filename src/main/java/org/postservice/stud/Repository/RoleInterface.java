package org.postservice.stud.Repository;

import org.postservice.stud.Model.Role;
import org.postservice.stud.RoleEnum.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface RoleInterface extends JpaRepository<Role, Integer> {
    Optional<Role> getRoleById(Integer id);
    Optional<Role> getRoleByName(RoleName name);
}
