package org.postservice.stud.DTO;

import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class CreatedUserResponse {
    private Integer id;
    private String username;
    private List<AnimalDTO> animals;
    private Set<RoleDTO> roles;
    private int status;

    public CreatedUserResponse(Integer id, String username, List<AnimalDTO> animals, Set<RoleDTO> roles, int status) {
        this.id = id;
        this.username = username;
        this.animals = animals;
        this.roles = roles;
        this.status = status;
    }
}
