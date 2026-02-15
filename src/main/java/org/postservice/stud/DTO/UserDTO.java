package org.postservice.stud.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.postservice.stud.Model.User;
import org.postservice.stud.Validation.ValidUserName;

import java.util.List;
import java.util.Set;

@Builder
@Getter
@AllArgsConstructor
public class UserDTO {
    @NotNull
    private int userId;
    @ValidUserName
    private String name;
    private List<AnimalDTO> animals;
    @NotNull
    private Set<RoleDTO> roles;

    public static UserDTO convertToDto(User user) {
        return UserDTO.builder()
                .userId(user.getId())
                .name(user.getUsername())
                .animals(AnimalDTO.convertToDTO(user.getAnimals()))
                .roles(RoleDTO.convertToRoleDtoS(user.getRoles()))
                .build();
    }
    public static List<UserDTO> convertToUserDtoList(List<User> users) {
        return users.stream()
                .map(UserDTO::convertToDto)
                .toList();
    }
}
