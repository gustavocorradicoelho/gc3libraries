package br.com.gc3ti.validators;

import br.com.gc3ti.annotations.AllowedTypes;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

public class AllowedTypesValidator implements ConstraintValidator<AllowedTypes, List<?>> {
    private Class<?>[] allowed;

    @Override
    public void initialize(AllowedTypes constraintAnnotation) {
        this.allowed = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(List<?> items, ConstraintValidatorContext context) {
        if (items == null) return true; // deixa nulo passar
        for (Object item : items) {
            boolean valid = false;
            for (Class<?> type : allowed) {
                if (type.isInstance(item)) {
                    valid = true;
                    break;
                }
            }
            if (!valid) {
                return false;
            }
        }
        return true;
    }
}
