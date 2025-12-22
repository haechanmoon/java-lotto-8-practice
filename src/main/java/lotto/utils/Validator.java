package lotto.utils;

public class Validator {
    public static void validateIsEmpty(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 값을 입력해주세요.");
        }
    }
}
