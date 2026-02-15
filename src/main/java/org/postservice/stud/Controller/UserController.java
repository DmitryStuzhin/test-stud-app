package org.postservice.stud.Controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.postservice.stud.DTO.CreateUserDTO;
import org.postservice.stud.DTO.RoleDTO;
import org.postservice.stud.DTO.UserDTO;
import org.postservice.stud.Model.User;
import org.postservice.stud.RoleEnum.RoleName;
import org.postservice.stud.Service.Interface.AnimalService;
import org.postservice.stud.Service.Interface.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/student-app/user")
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;
    private final AnimalService animalService;

    @GetMapping()
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        List<UserDTO> userDTOS = UserDTO.convertToUserDtoList(users);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(
                      userDTOS
                );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable @NotNull Integer id) {
        User user =
                userService.getUserById(id);
        return ResponseEntity.ok(UserDTO.convertToDto(user));
    }
    @GetMapping("/role/{role}")
    public ResponseEntity<List<UserDTO>> getUserByRole(@PathVariable @NotNull RoleName role) {
        List<User> users =
                userService.getUserByRole(role);

        return ResponseEntity.ok(
                UserDTO.convertToUserDtoList(users)
        );
    }

    @PostMapping()
    public ResponseEntity<UserDTO> createUser(@RequestBody @Valid CreateUserDTO user) {
        User createdUser =
                userService.addUser(user.getUsername(), user.getRole());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UserDTO.convertToDto(createdUser));
    }
    @PutMapping("/{userId}/role")
    public ResponseEntity<UserDTO> toAppointRoleToUser(@PathVariable @NotNull Integer userId,
                                                       @RequestBody @Valid RoleDTO roleDTO) {
        User user =
                userService.setRole(userId, roleDTO.getRole_name());
        return ResponseEntity.ok(
                UserDTO.convertToDto(user)
        );
    }
}
