package com.alexandria.academic_management_system.validation.validator;

import com.alexandria.academic_management_system.repository.StudentRepository;
import com.alexandria.academic_management_system.validation.annotation.UniqueEmail;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {

    private StudentRepository studentRepository;

    @Override
    public void initialize(UniqueEmail constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if(email == null || email.isBlank()) {
            return true;
        }
        return !studentRepository.existsByEmail(email);
    }
}
