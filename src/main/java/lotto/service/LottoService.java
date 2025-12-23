package lotto.service;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;

public class LottoService {

    public String printLotto(Lottos lottos) {
        return lottos.toString();
    }

    public int lottoCount(int money) {
        return money / 1000;
    }

    public Lottos generateLottos(int lottoCount, Supplier<List<Integer>> numberGenerator) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < lottoCount; i++) {
            lottos.add(new Lotto(numberGenerator.get()));
        }
        return new Lottos(lottos);
    }

    private int matchCount(Lotto lotto, WinningNumbers winNums) {
        return lotto.containWinning(winNums);
    }

    private boolean matchBonus(Lotto lotto, int bonus) {
        return lotto.containBonus(bonus);
    }

    public Map<Rank, Integer> mapping(Lottos lottos, WinningNumbers winNums, int bonus) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }
        for (Lotto lotto : lottos.getLottos()) {
            int matchCount = matchCount(lotto, winNums);
            boolean matchBonus = matchBonus(lotto, bonus);
            Rank rank = Rank.valueOf(matchCount, matchBonus);
            result.put(rank, result.get(rank) + 1);
        }
        return result;
    }

    public double calculateRatio(int money, Map<Rank, Integer> result) {
        double totalPrize = 0;
        for (Rank rank : Rank.values()) {
            totalPrize += rank.getWinPrize() * result.get(rank);
        }
        return (totalPrize / money) * 100;
    }

}
