package lotto.controller;

import lotto.domain.Lottos;
import lotto.domain.WinningNumbers;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;
import camp.nextstep.edu.missionutils.Randoms;

public class LottoGame {

    public void start() {
        int money = initMoney();
        Lottos lottos = buyLottos(money);
        WinningNumbers winningNumbers = initWinningNumbers();
        int bonusNumber = initBonusNumber();
        showResult(lottos, winningNumbers, bonusNumber, money);
    }

    private void showResult(Lottos lottos, WinningNumbers winningNumbers, int bonusNumber, int money) {
        LottoService service = new LottoService();
        OutputView.printResult(service.mapping(lottos, winningNumbers, bonusNumber));

        double ratio = service.calculateRatio(money,
                service.mapping(lottos, winningNumbers, bonusNumber));
        OutputView.printRatio(ratio);
    }

    private int initBonusNumber() {
        while (true) {
            try {
                OutputView.requestBonusNumber();
                return InputView.bonusNumberInput();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int initMoney() {
        while (true) {
            try {
                OutputView.requestMoneyInput();
                return InputView.moneyInput();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Lottos buyLottos(int money) {
        LottoService service = new LottoService();
        Lottos lottos = service.generateLottos(service.lottoCount(money),
                () -> Randoms.pickUniqueNumbersInRange(1, 45, 6));
        OutputView.printLottos(service.printLotto(lottos), service.lottoCount(money));
        return lottos;
    }

    private WinningNumbers initWinningNumbers() {
        while (true) {
            try {
                OutputView.requestWinningNumbers();
                return new WinningNumbers(InputView.winningNumbersInput());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

}
