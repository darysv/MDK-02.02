package task5.validators;

import task5.exceptions.ValidateException;
import task5.exceptions.ValidateNameException;

public class NameValidator implements Validator {
    @Override
    public void validate(final String name) throws ValidateException {
        if (name == null || name.isEmpty()) {
            throw new ValidateNameException("Имя не должно быть пустым");
        }
    }
}