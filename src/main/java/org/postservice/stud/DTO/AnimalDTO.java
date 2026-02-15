package org.postservice.stud.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.postservice.stud.Model.Animal;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AnimalDTO {
    @NotNull
    private int animal_id;
    @NotBlank(message = "Имя животного не может быть пустым")
    @Size(min = 3, max = 10, message = "Имя животного должно содержать от 3 до 10 символов")
    private String name;
    @NotNull
    private String ownerName;

    public AnimalDTO(Animal animal) {
        this.animal_id = animal.getId();
        this.name = animal.getName();
        this.ownerName = animal.getOwner() == null ? null : animal.getOwner().getUsername();
    }

    public static AnimalDTO convertToDTO(Animal animal) {
        return AnimalDTO.builder()
                .animal_id(animal.getId())
                .name(animal.getName())
                .ownerName(animal.getOwner().getUsername())
                .build();
    }

    public static List<AnimalDTO> convertToDTO(List<Animal> animals) {
        List<AnimalDTO> animalDTOS =
                animals.stream()
                        .map(AnimalDTO::convertToDTO)
                        .toList();
        return animalDTOS;
    }
}
