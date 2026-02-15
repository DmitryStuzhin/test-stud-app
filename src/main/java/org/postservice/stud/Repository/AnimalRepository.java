package org.postservice.stud.Repository;

import org.postservice.stud.Model.Animal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnimalRepository extends JpaRepository<Animal, Integer> {
    List<Animal> getAnimalById(Integer id);
    List<Animal> getAnimalByOwnerId(Integer id);
}
