package com.example.EEIC.Validations;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = VisibilityClassValidator.class)
public @interface Visiblity {
    String message() default "Enter a Valid value PUBLIC or PRIVATE";
    Class<?>[] groups() default{};
    Class<? extends Payload>[] payload() default{};
}
