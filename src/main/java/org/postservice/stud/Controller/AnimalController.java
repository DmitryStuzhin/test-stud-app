package org.postservice.stud.Controller;

import lombok.RequiredArgsConstructor;
import org.postservice.stud.DTO.AnimalDTO;
import org.postservice.stud.DTO.AnimalRequest;
import org.postservice.stud.Model.Animal;
import org.postservice.stud.Service.Interface.AnimalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/student-app/animal")
@RequiredArgsConstructor
public class AnimalController {
    private final AnimalService animalService;

    @GetMapping("/owner/{id}")
    public ResponseEntity<List<AnimalDTO>> getAnimalByUserId(@PathVariable Integer id) {
        List<AnimalDTO> animalDTOS =
                AnimalDTO.convertToDTO(animalService.getAnimalByUserId(id));
        return ResponseEntity.ok(
                animalDTOS
        );
    }
    @PostMapping("/create")
    public ResponseEntity<AnimalDTO> createAnimal(@RequestBody AnimalRequest animalRequest) {
        Animal animal =
                animalService.addAnimal(animalRequest.getAnimalName(), animalRequest.getUserId());
        return ResponseEntity.ok(
                AnimalDTO.convertToDTO(animal)
        );
    }
}
