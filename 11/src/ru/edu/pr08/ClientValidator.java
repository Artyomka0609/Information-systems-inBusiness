package ru.edu.pr08;

import java.util.*;

public class ClientValidator {
    private static final int MAX_NAME_LENGTH = 45;

    public List<String> validate(ClientDraft draft) {
        List<String> errors = new ArrayList<>();
        if (!draft.inn().matches("[0-9]{10}([0-9]{2})?"))
            errors.add("ИНН должен содержать 10 или 12 цифр");
        String name = draft.name();
        if (name.isEmpty() || name.codePointCount(0, name.length()) > MAX_NAME_LENGTH)
            errors.add("Длина названия должна быть от 1 до " + MAX_NAME_LENGTH);
        if (!draft.email().matches("[^@]+@[^@]+"))
            errors.add("В email нужны один @ и две непустые части");
        return errors;
    }
}