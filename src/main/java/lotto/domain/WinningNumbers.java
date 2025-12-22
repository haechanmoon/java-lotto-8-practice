package lotto.domain;

import java.util.List;

public class WinningNumbers {

    private final List<Integer> winNum;

    public WinningNumbers(List<Integer> winNum) {
        this.winNum = winNum;
    }

    /*당첨번호가 무슨일을 할 수 있을까?
    로또번호가 할 일이랑 당첨번호가 할 일이랑 좀 헷갈리네.
    당첨번호가 일을하는게 더 나을수도 있다고 생각하긴하는데...
     */

    public boolean containNum(int bonus) {
        if (winNum.contains(bonus)) {
            return true;
        }
        return false;
    }
}
