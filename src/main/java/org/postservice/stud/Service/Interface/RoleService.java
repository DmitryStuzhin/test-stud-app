package org.postservice.stud.Service.Interface;

import org.postservice.stud.Model.Role;
import org.postservice.stud.RoleEnum.RoleName;

import java.util.Optional;

public interface RoleService {
    Role getRoleById(Integer id);
    Role getRoleByRole_name(RoleName name);

}
