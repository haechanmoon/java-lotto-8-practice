package lotto.domain;

public enum Rank {

    MISS(0, false, 0),
    FIFTH(3, false, 5000),
    FOURTH(4, false, 50000),
    THIRD(5, false, 1500000),
    SECOND(5, true, 30000000),
    FIRST(6, false, 2000000000);

    private final int countOfMatch;
    private final boolean matchBonus;
    private final int winningMoney;


    Rank(int countOfMatch, boolean matchBonus, int winningMoney) {
        this.countOfMatch = countOfMatch;
        this.matchBonus = matchBonus;
        this.winningMoney = winningMoney;
    }

    public static Rank valueOf(int matchCount, boolean matchBonus) {
        if (matchCount < 3) {
            return MISS;
        }

        if (matchCount == 5 && matchBonus) {
            return SECOND;
        }

        for (Rank rank : Rank.values()) {
            if (rank.countOfMatch == matchCount && rank != SECOND) {
                return rank;
            }
        }

        return MISS;
    }

    public int getMatchCount() {
        return this.countOfMatch;
    }

    public boolean isMatchBonus() {
        return this.matchBonus;
    }

    public int getWinningMoney() {
        return winningMoney;
    }
}
