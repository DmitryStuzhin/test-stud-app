package org.postservice.stud.Exceptions;

import org.postservice.stud.Exceptions.AbstreactException.NotFoundException;

public class RoleNotFoundException extends NotFoundException {
    public RoleNotFoundException(String roleName) {
        super(
                String.format("Role %s was not found", roleName)
        );
    }
    public RoleNotFoundException(Integer roleId) {
        super(
                String.format("Role with id %d was not found", roleId)
        );
    }
    public static RoleNotFoundException byRoleId(Integer id) {
        return new RoleNotFoundException(id);
    }
    public static RoleNotFoundException byRoleName(String roleName) {
        return new RoleNotFoundException(roleName);
    }
}
