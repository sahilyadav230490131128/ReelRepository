package com.example.EEIC.Validations;

import com.example.EEIC.Entities.Visibility;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class VisibilityClassValidator implements ConstraintValidator<Visiblity, String> {
    @Override
    public boolean isValid(String  value, ConstraintValidatorContext constraintValidatorContext) {
        if(value==null)
        {
            return false;
        }
        try{
            Visibility.valueOf(value.toUpperCase());
            return  true;
        }
        catch (Exception ex)
        {
            return false;
        }
    }
}
