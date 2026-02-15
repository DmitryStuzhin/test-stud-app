package org.postservice.stud.Validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = UserNameValidator.class)
@Documented
public @interface ValidUserName {
    String message() default "Неккоректное имя пользователя";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

    int min() default 3;
    int max() default 15;
}
