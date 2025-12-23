package lotto.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.List;
import lotto.utils.Validator;

public class InputView {
    public static int moneyInput() {
        String input = Console.readLine();
        Validator.validateIsEmpty(input);
        Validator.validateIsNotDigit(input);
        Validator.validateIsNotUnit(input);
        return Integer.parseInt(input);
    }

    public static List<Integer> winningNumbersInput() {
        String input = Console.readLine();
        List<String> winNumsStr = List.of(input.split(","));
        List<Integer> winNums = new ArrayList<>();
        for (String val : winNumsStr) {
            winNums.add(Integer.parseInt(val));
        }
        return winNums;
    }

    public static int bonusNumberInput() {
        String input = Console.readLine();
        Validator.validateIsEmpty(input);
        Validator.validateIsNotDigit(input);
        Validator.validateNumRange(input);
        return Integer.parseInt(input);
    }
}
