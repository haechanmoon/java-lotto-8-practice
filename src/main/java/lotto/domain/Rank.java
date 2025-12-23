package lotto.domain;

public enum Rank {

    MISS(0, false, 0),
    FIFTH(3, false, 5000),
    FOURTH(4, false, 50000),
    THIRD(5, false, 1500000),
    SECOND(5, true, 30000000),
    FIRST(6, false, 2000000000);

    private final int matchCount;
    private final boolean matchBonus;
    private final int winPrize;

    Rank(int matchNum, boolean matchBonus, int winPrize) {
        this.matchCount = matchNum;
        this.matchBonus = matchBonus;
        this.winPrize = winPrize;
    }

    public static Rank valueOf(int matchCount, boolean bonus) {
        if (matchCount < 3) {
            return MISS;
        }
        for (Rank rank : Rank.values()) {
            if (rank.match(matchCount, bonus)) {
                return rank;
            }
        }
        return MISS;
    }

    private boolean match(int matchNum, boolean matchBonus) {
        if (this.matchCount != matchNum) {
            return false;
        }
        if (matchNum != 5) {
            return true;
        }
        return this.matchBonus == matchBonus;
    }

    public int getWinPrize() {
        return winPrize;
    }

    public int getMatchCount() {
        return matchCount;
    }

}
