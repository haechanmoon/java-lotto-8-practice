package lotto.domain;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class Lottos {

    private final List<Lotto> lottos;

    public Lottos(List<Lotto> lottos) {
        this.lottos = lottos;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Lotto lotto : lottos) {
            sb.append(lotto.toString()).append("\n");
        }
        return sb.toString();
    }

    public Map<Rank, Integer> calculateResult(WinningNumbers winningNumbers, int bonusNumber) {
        Map<Rank, Integer> result = new EnumMap<>(Rank.class);
        for (Rank rank : Rank.values()) {
            result.put(rank, 0);
        }
        for (Lotto lotto : lottos) {
            int matchCount = lotto.countMatch(winningNumbers);
            boolean matchBonus = lotto.contains(bonusNumber);
            Rank rank = Rank.valueOf(matchCount, matchBonus);

            result.put(rank, result.get(rank) + 1);
        }
        return result;
    }

    public int getLottosSize() {
        return lottos.size();
    }
}
