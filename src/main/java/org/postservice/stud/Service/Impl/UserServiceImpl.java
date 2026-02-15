package org.postservice.stud.Service.Impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.postservice.stud.Exceptions.UserNotFoundException;
import org.postservice.stud.Model.User;
import org.postservice.stud.Repository.UserRepository;
import org.postservice.stud.RoleEnum.RoleName;
import org.postservice.stud.Service.Interface.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleServiceImpl roleService;


    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();
        if(users.isEmpty()) {
            throw UserNotFoundException.byAllUsers();
        }
        return users;
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserById(Integer userId) {
        log.info("get User by id {}", userId);
        return userRepository.getUserById(userId).orElseThrow(
                () ->  {
                    log.error("User not found with id: {}", userId);
                    return UserNotFoundException.byId(userId);
                }
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getUserByRole(RoleName role) {
       List<User> users =
               userRepository.findByRoles_Name(role);
       if(users.isEmpty()) {
           throw UserNotFoundException.byRoleName(role);
       }
       return users;
    }

    @Override
    @Transactional
    public User addUser(String username, RoleName roleName) {
        if(!exitsUserByUser_name(username)) {
            throw UserNotFoundException.byUserName(username);
        }
        User user = new User(username);
        user.addRole(roleService.getRoleByRole_name(roleName));
        return save(user);
    }

    @Override
    @Transactional
    public User setRole(Integer userId, RoleName roleName) {
        log.info("Assigning role '{}' to user with id: {}", roleName, userId);
        User user = userRepository.getUserById(userId).orElseThrow(
                () -> UserNotFoundException.byId(userId)
        );
        user.addRole(roleService.getRoleByRole_name(roleName));

        log.info("Role '{}' successfully assigned to user {}", roleName, userId);
        return userRepository.save(user);
    }

    private boolean exitsUserByUser_name(String username) {
        Optional<User> user = userRepository.findByUsername(username);
        return user.isEmpty();
    }
    private User save(User user) {
        return userRepository.save(user);
    }
}
