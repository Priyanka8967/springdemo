package com.priyanka.springbootwebproject.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD,ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {EmployeeRoleConstraint.class})
public @interface EmployeeRoleValidation {

    String message() default "Employee role should be ADMIN and USER";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };

}
