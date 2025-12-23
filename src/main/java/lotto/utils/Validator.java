package lotto.utils;

public class Validator {
    public static void validateIsEmpty(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException(Messages.ERROR_IS_BLANK);
        }
    }

    public static void validateIsNotDigit(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException(Messages.ERROR_IS_NOT_DIGIT);
        }
    }

    public static void validateIsNotUnit(String input) {
        if ((Integer.parseInt(input) % 1000) != 0 || input.equals("0")) {
            throw new IllegalArgumentException(Messages.ERROR_IS_NOT_UNIT);
        }
    }

    public static void validateNumRange(String input) {
        if (Integer.parseInt(input) < 1 || Integer.parseInt(input) > 45) {
            throw new IllegalArgumentException(Messages.ERROR_RANGE_OUT);
        }
    }
}
