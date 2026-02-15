package org.postservice.stud.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.postservice.stud.Model.Role;
import org.postservice.stud.RoleEnum.RoleName;

import java.util.Set;
import java.util.stream.Collectors;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class RoleDTO {
    @NotNull
    private RoleName role_name;

    public static RoleDTO convertToRoleDto(Role role) {
        return RoleDTO.builder()
                .role_name(role.getName())
                .build();
    }


    public static Set<RoleDTO> convertToRoleDtoS(Set<Role> roles) {
        Set<RoleDTO> roleDTOS =
                roles.stream()
                        .map(RoleDTO::convertToRoleDto)
                        .collect(Collectors.toSet());
        return roleDTOS;
    }

}
