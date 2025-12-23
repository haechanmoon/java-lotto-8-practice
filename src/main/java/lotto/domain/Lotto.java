package lotto.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.utils.Validator;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        Validator.validateLottoSize(numbers);
        Validator.validateLottoDuplicate(numbers);
        Validator.validateLottoRange(numbers);
        List<Integer> sortedNumbers = new ArrayList<>(numbers);
        Collections.sort(sortedNumbers);
        this.numbers = sortedNumbers;
    }

    public int containWinning(WinningNumbers winNum) {
        int count = 0;
        for (Integer num : numbers) {
            if (winNum.containNum(num)) {
                count++;
            }
        }
        return count;
    }

    public boolean containBonus(int bonus) {
        return this.numbers.contains(bonus);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }

}
