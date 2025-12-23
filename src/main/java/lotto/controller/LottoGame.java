package lotto.controller;

import java.util.List;
import lotto.domain.Lottos;
import lotto.domain.WinningNumbers;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class LottoGame {

    public void start() {
        OutputView.requestMoneyInput();
        int money = InputView.moneyInput();
        LottoService service = new LottoService();
        Lottos lottos = service.generateLottos(service.lottoCount(money));
        OutputView.printLottos(service.printLotto(lottos), service.lottoCount(money));
        OutputView.requestWinningNumbers();
        List<Integer> winNums = InputView.winningNumbersInput();
        WinningNumbers winNumbers = new WinningNumbers(winNums);
        OutputView.requestBonusNumber();
        int bonusNum = InputView.bonusNumberInput();
        OutputView.printResult(service.mapping(lottos, winNumbers, bonusNum));
        double ratio = service.calculateRatio(money, service.mapping(lottos, winNumbers, bonusNum));
        OutputView.printRatio(ratio);
    }

}
