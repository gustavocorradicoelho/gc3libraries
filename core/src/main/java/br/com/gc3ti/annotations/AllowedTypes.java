package br.com.gc3ti.annotations;

import br.com.gc3ti.validators.AllowedTypesValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AllowedTypesValidator.class)
@Target({ElementType.PARAMETER, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface AllowedTypes {
    Class<?>[] value();

    String message() default "Tipo inválido na lista";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
