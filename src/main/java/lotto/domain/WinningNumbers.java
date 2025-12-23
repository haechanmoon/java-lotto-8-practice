package lotto.domain;

import java.util.List;

public class WinningNumbers {

    private final List<Integer> winNum;

    public WinningNumbers(List<Integer> winNum) {
        this.winNum = winNum;
    }

    public boolean containNum(int num) {
        if (winNum.contains(num)) {
            return true;
        }
        return false;
    }
}
