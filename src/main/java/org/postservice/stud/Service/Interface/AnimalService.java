package org.postservice.stud.Service.Interface;

import org.postservice.stud.Model.Animal;

import java.util.List;

public interface AnimalService {
    List<Animal> getAnimalById(Integer id);
    List<Animal> getAnimalByUserId(Integer id);
    Animal addAnimal(String animalName, int userId);

}
