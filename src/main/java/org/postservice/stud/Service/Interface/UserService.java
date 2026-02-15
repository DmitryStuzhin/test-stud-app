package org.postservice.stud.Service.Interface;

import org.postservice.stud.Model.User;
import org.postservice.stud.RoleEnum.RoleName;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(Integer id);
    List<User> getUserByRole(RoleName role);
    @Transactional
    User addUser(String user_name, RoleName roleName);
    User setRole(Integer id, RoleName roleName);
}
