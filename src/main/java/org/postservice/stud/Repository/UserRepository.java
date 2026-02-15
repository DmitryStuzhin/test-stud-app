package org.postservice.stud.Repository;

import org.postservice.stud.Model.User;
import org.postservice.stud.RoleEnum.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    //    List<User> findAll();
    Optional<User> getUserById(Integer id);
    List<User> findByRoles_Name(RoleName roleName);  // вместо getUserByRoles_Name

    Optional<User> findByUsername(String username);  // вместо getUserByUsername

    // Дополнительные полезные методы:
    boolean existsByUsername(String username);

    List<User> findByUsernameContaining(String username);
}
