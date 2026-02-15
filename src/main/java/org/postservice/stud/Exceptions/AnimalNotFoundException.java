package org.postservice.stud.Exceptions;

import org.postservice.stud.Exceptions.AbstreactException.NotFoundException;


public class AnimalNotFoundException extends NotFoundException {
    public AnimalNotFoundException(Integer animalId) {
        super(
                String.format("Animal with id %d was not found", animalId)
        );
    }

    public static AnimalNotFoundException biId(Integer id) {
        return new AnimalNotFoundException(id);
    }
}
