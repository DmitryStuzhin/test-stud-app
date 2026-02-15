package org.postservice.stud.Exceptions.AbstreactException;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class NotFoundException extends RuntimeException{
    private String message;
    private final HttpStatus status = HttpStatus.NOT_FOUND;
    public NotFoundException(String message) {
        super(message);
    }
}
