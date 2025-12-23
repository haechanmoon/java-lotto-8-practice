package lotto.domain;

import java.util.List;

import lotto.utils.Validator;

public class WinningNumbers {

    private final List<Integer> winNum;

    public WinningNumbers(List<Integer> winNum) {
        Validator.validateLottoSize(winNum);
        Validator.validateLottoDuplicate(winNum);
        Validator.validateLottoRange(winNum);
        this.winNum = winNum;
    }

    public boolean containNum(int num) {
        if (winNum.contains(num)) {
            return true;
        }
        return false;
    }
}