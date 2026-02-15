package org.postservice.stud.Validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UserNameValidator implements ConstraintValidator<ValidUserName, String> {

    private int min;
    private int max;
    private String message;


    @Override
    public void initialize(ValidUserName annotation) {
        this.min = annotation.min();
        this.max = annotation.max();
        this.message = annotation.message();
    }

    @Override
    public boolean isValid(String val, ConstraintValidatorContext context) {
        if(val == null) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Имя не может быть null")
                    .addConstraintViolation();
            return false;
        }
        if(val.trim().isEmpty()) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("Имя не может быть пусиым")
                    .addConstraintViolation();

            return false;
        }
        if(val.length() < min) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(String.format("Имя не может быть короче %d символов", min))
                    .addConstraintViolation();

            return false;
        }
        if(val.length() > max) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(String.format("Имя пользователя не может быть длинее %d символов", max));

            return false;
        }

        return true;
    }
}
