package lotto.domain;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateSize(numbers);
        validateDuplicate(numbers);
        Collections.sort(numbers);
        this.numbers = numbers;
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    private void validateDuplicate(List<Integer> numbers) {
        HashSet<Integer> lottoNumbers = new HashSet<>(numbers);
        if (lottoNumbers.size() != numbers.size()) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 중복될 수 없습니다.");
        }
    }

    public int containsWinning(WinningNumbers winNum) {
        int count = 0;
        for (Integer num : numbers) {
            if (winNum.containNum(num)) {
                count++;
            }
        }
        return count;
    }

    public boolean containsBonus(int bonus) {
        return this.numbers.contains(bonus);
    }

    @Override
    public String toString() {
        return numbers.toString();
    }


}
