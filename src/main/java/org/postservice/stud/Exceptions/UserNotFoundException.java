package org.postservice.stud.Exceptions;

import org.postservice.stud.Exceptions.AbstreactException.NotFoundException;
import org.postservice.stud.Model.User;
import org.postservice.stud.RoleEnum.RoleName;

public class UserNotFoundException extends NotFoundException {

    public UserNotFoundException() {
        super("Users are missing");
    }

    public UserNotFoundException(Integer userId) {
        super(
                String.format("User with id %d was not found", userId)
        );
    }
    public UserNotFoundException(String username) {
        super(
                String.format("User %s was not found", username)
        );
    }
    public UserNotFoundException(RoleName roleName) {
        super(
                String.format("User with %s was not found", roleName)
        );
    }
    public static UserNotFoundException byId(Integer userId) {
        return new UserNotFoundException(userId);
    }
    public static UserNotFoundException byUserName(String username) {
        return new UserNotFoundException(username);
    }
    public static UserNotFoundException byRoleName(RoleName roleName) {
        return new UserNotFoundException(roleName);
    }
    public static UserNotFoundException byAllUsers() {
        return new UserNotFoundException();
    }
}
