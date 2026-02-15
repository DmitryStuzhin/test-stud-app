package org.postservice.stud.Service.Impl;

import lombok.RequiredArgsConstructor;
import org.postservice.stud.Exceptions.RoleNotFoundException;
import org.postservice.stud.Model.Role;
import org.postservice.stud.Repository.RoleInterface;
import org.postservice.stud.RoleEnum.RoleName;
import org.postservice.stud.Service.Interface.RoleService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final RoleInterface roleRep;

    @Override
    public Role getRoleById(Integer id) {
        Optional<Role> role = roleRep.getRoleById(id);
        return role.orElseThrow(
                () -> RoleNotFoundException.byRoleId(id)
        );
    }

    @Override
    public Role getRoleByRole_name(RoleName roleName) {
        Optional<Role> role = roleRep.getRoleByName(roleName);
        return role.orElseThrow(
                () -> RoleNotFoundException.byRoleName(roleName.name())
        );
    }


}
