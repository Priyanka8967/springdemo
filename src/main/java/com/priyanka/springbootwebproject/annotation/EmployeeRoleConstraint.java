package com.priyanka.springbootwebproject.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.lang.annotation.Annotation;
import java.util.List;

public class EmployeeRoleConstraint implements ConstraintValidator<EmployeeRoleValidation,String>{
    @Override
    public boolean isValid(String inputValue, ConstraintValidatorContext context) {
        List<String> roles = List.of("USER","ADMIN");
        return roles.contains(inputValue);
    }
}
