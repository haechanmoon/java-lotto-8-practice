package lotto.domain;

import java.util.List;

public class Lotto {
    private final List<Integer> numbers;

    public Lotto(List<Integer> numbers) {
        validateSize(numbers);
        this.numbers = numbers;
    }

    private void validateSize(List<Integer> numbers) {
        if (numbers.size() != 6) {
            throw new IllegalArgumentException("[ERROR] 로또 번호는 6개여야 합니다.");
        }
    }

    public int containsWinning(List<Integer> numbers) {
        int count = 0;
        for (Integer num : numbers) {
            if (this.numbers.contains(num)) {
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
