package org.postservice.stud.DTO;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.postservice.stud.RoleEnum.RoleName;
import org.postservice.stud.Validation.ValidUserName;

@Getter
@Setter
@AllArgsConstructor
public class CreateUserDTO {
    @ValidUserName
    private String username;
    @NotNull
    private RoleName role;
}
