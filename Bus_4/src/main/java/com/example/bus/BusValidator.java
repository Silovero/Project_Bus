package com.example.bus;

import java.util.regex.Pattern;

public final class BusValidator {
    private static final Pattern NUMBER_PATTERN = Pattern.compile("\\d{4}[A-Z]{2}");
    private static final Pattern MODEL_PATTERN = Pattern.compile("[A-Za-z0-9][A-Za-z0-9 \\-]{1,49}");
    private static final int MAX_MILEAGE = 10_000_000;

    private BusValidator() {}

    public static void validateNumber(String number) {
        if (number == null || !NUMBER_PATTERN.matcher(number).matches()) {
            throw new ValidationException(
                    "Неверный номер автобуса: '" + number + "'. Ожидается 4 цифры + 2 заглавные латинские буквы (например, 1234AB)");
        }
    }

    public static void validateModel(String model) {
        if (model == null || !MODEL_PATTERN.matcher(model).matches()) {
            throw new ValidationException(
                    "Неверная модель: '" + model + "'. Допустимы буквы, цифры, пробел и дефис (2-50 символов)");
        }
    }

    public static void validateMileage(int mileage) {
        if (mileage < 0 || mileage > MAX_MILEAGE) {
            throw new ValidationException(
                    "Неверный пробег: " + mileage + ". Допустимо от 0 до " + MAX_MILEAGE);
        }
    }
}