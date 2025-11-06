package student.entity;

import student.annotations.MinAge;
import student.annotations.MinLengthForPassword;
import student.annotations.NotNull;
import student.service.IValidator;

import java.lang.reflect.Field;

public class Validator implements IValidator {
    @Override
    public void validate(Object obj) throws IllegalAccessException {
        for (Field field : obj.getClass().getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);

            // Check @NotNull
            if (field.isAnnotationPresent(NotNull.class)) {
                if (value == null) {
                    throw new RuntimeException(field.getName() + " cannot be null!");
                }
            }

            // Check @MinAge
            if (field.isAnnotationPresent(MinAge.class)) {
                int minAge = field.getAnnotation(MinAge.class).value();
                if (value instanceof Integer && (int) value < minAge) {
                    try {
                        throw new RuntimeException(field.getName() + " must be at least " + minAge);
                    }catch (Exception e){
                        System.out.println(e.getMessage());
                    }
                }
            }

            // Check @PasswordLength
            if (field.isAnnotationPresent(MinLengthForPassword.class)) {
                MinLengthForPassword pl = field.getAnnotation(MinLengthForPassword.class);
                if (value instanceof String) {
                    int len = ((String) value).length();
                    if (len < pl.min()) {
                        try {
                            throw new RuntimeException(field.getName() +
                                    " length must be between " + pl.min());
                        }catch (Exception e){
                            System.out.println(e.getMessage());
                        }
                    }
                }
            }
        }
    }
}
