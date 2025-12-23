package lotto.utils;

import java.util.HashSet;
import java.util.List;

public class Validator {
    public static void validateIsEmpty(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException(Messages.ERROR_IS_BLANK);
        }
    }

    public static void validateLottoSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException(Messages.ERROR_LOTTO_SIZE);
        }
    }

    public static void validateLottoDuplicate(List<Integer> numbers) {
        HashSet<Integer> uniqueNumbers = new HashSet<>(numbers);
        if (uniqueNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException(Messages.ERROR_LOTTO_DUPLICATE);
        }
    }

    public static void validateLottoRange(List<Integer> numbers) {
        for (Integer number : numbers) {
            if (number < 1 || number > 45) {
                throw new IllegalArgumentException(Messages.ERROR_RANGE_OUT);
            }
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
