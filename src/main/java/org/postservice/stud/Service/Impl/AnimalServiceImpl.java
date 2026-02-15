package org.postservice.stud.Service.Impl;

import lombok.RequiredArgsConstructor;
import org.postservice.stud.Exceptions.AnimalNotFoundException;
import org.postservice.stud.Exceptions.UserNotFoundException;
import org.postservice.stud.Model.Animal;
import org.postservice.stud.Model.User;
import org.postservice.stud.Repository.AnimalRepository;
import org.postservice.stud.Service.Interface.AnimalService;
import org.postservice.stud.Service.Interface.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnimalServiceImpl implements AnimalService {
    private final AnimalRepository animaRepository;
    private final UserService userService;

    @Override
    public List<Animal> getAnimalById(Integer id) {
        List<Animal> animals = animaRepository.getAnimalById(id);
        if (animals.isEmpty())
            throw new AnimalNotFoundException(id);
        return animals;
    }

    @Override
    public List<Animal> getAnimalByUserId(Integer id) {
        List<Animal> animals = animaRepository.getAnimalByOwnerId(id);
        if(animals.isEmpty())
            throw UserNotFoundException.byId(id);
        return animals;
    }

    @Override
    public Animal addAnimal(String animalName, int userId) throws UserNotFoundException {
        User user =
                userService.getUserById(userId);
        Animal animal = new Animal(animalName);
        animal.addOwner(user);
        return animaRepository.save(animal);
    }
}
