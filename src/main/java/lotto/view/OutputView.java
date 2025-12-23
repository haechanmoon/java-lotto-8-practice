package lotto.view;

import java.util.Map;
import lotto.domain.Rank;
import lotto.utils.Messages;

public class OutputView {

    private static final String NEXT_LINE = "\n";

    public static void requestMoneyInput() {
        System.out.println(NEXT_LINE + Messages.REQUEST_MONEY_INPUT);
    }

    public static void printLottos(String lottos, int count) {
        System.out.println(NEXT_LINE + count + Messages.PRINT_LOTTO_COUNT);
        System.out.println(lottos);
    }

    public static void requestWinningNumbers() {
        System.out.println(NEXT_LINE + Messages.REQUEST_WIN_NUMBER);
    }

    public static void requestBonusNumber() {
        System.out.println(NEXT_LINE + Messages.REQUEST_BONUS_NUMBER);
    }

    public static void printResult(Map<Rank, Integer> result) {

        for (Rank rank : Rank.values()) {
            if (rank == Rank.MISS) {
                continue;
            }
            int count = result.getOrDefault(rank, 0);
            StringBuilder resultBoard = new StringBuilder();
            resultBoard.append(rank.getMatchCount()).append("개 일치");
            if (rank == Rank.SECOND) {
                resultBoard.append(", 보너스 볼 일치");
            }
            System.out.printf("%s (%,d원) - %d개%n", resultBoard, rank.getWinPrize(), count);
        }
    }

    public static void printRatio(double ratio) {
        System.out.printf(Messages.PRINT_RATIO, ratio);
    }
}
