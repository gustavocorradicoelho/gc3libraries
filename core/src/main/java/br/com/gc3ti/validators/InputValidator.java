package br.com.gc3ti.validators;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class InputValidator {

    private static final ValidatorFactory FACTORY =
            Validation.buildDefaultValidatorFactory();

    private static final Validator VALIDATOR =
            FACTORY.getValidator();

    /**
     *
     * @param object
     * @param <T>
     * @return
     */
    public static <T> T validate(T object) {
        if (object == null) {
            throw new IllegalArgumentException(
                    "Object cannot be null"
            );
        }

        Set<ConstraintViolation<T>> violations =
                VALIDATOR.validate(object);

        if (!violations.isEmpty()) {
            String errors = violations.stream()
                    .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                    .sorted()
                    .collect(Collectors.joining("; "));

            throw new IllegalArgumentException(errors);
        }

        return object;
    }
}