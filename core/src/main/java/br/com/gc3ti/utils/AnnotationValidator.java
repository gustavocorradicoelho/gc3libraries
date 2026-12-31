package br.com.gc3ti.utils;

import br.com.gc3ti.annotations.AllowedListTypes;

import java.lang.reflect.Field;
import java.util.List;

public class AnnotationValidator {
    public static void validate(Object obj) throws IllegalArgumentException {
        for (Field field : obj.getClass().getDeclaredFields()) {
            if (field.isAnnotationPresent(AllowedListTypes.class)) {
                field.setAccessible(true);
                try {
                    Object value = field.get(obj);
                    if (value instanceof List<?> list) {
                        AllowedListTypes annotation = field.getAnnotation(AllowedListTypes.class);
                        for (Object item : list) {
                            boolean valid = false;
                            for (Class<?> type : annotation.value()) {
                                if (type.isInstance(item)) {
                                    valid = true;
                                    break;
                                }
                            }
                            if (!valid) {
                                throw new IllegalArgumentException(
                                        "Item inválido na lista: " + item.getClass().getName()
                                );
                            }
                        }
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
