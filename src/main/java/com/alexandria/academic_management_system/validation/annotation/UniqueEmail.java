package com.alexandria.academic_management_system.validation.annotation;

import com.alexandria.academic_management_system.validation.validator.UniqueEmailValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = UniqueEmailValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface UniqueEmail {

    String message() default "The email is already registered";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
