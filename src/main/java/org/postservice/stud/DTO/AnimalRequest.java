package org.postservice.stud.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AnimalRequest {
    @NotNull
    private int userId;
    @NotBlank(message = "Имя животного не может быть пустым")
    @Size(min = 3, max = 10, message = "Имя животного должно содержать от 3 до 10 символов")
    private String animalName;
}
