package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class RankTest {

    @DisplayName("매칭 개수와 보너스 번호 여부로 1등을 찾는다.")
    @Test
    void findFirstRank() {
        Rank rank = Rank.valueOf(6, false);
        assertThat(rank).isEqualTo(Rank.FIRST);
    }

    @DisplayName("매칭 개수와 보너스 번호 여부로 2등을 찾는다.")
    @Test
    void findSecondRank() {
        Rank rank = Rank.valueOf(5, true);
        assertThat(rank).isEqualTo(Rank.SECOND);
    }

    @DisplayName("매칭 개수와 보너스 번호 여부로 3등을 찾는다.")
    @Test
    void findThirdRank() {
        Rank rank = Rank.valueOf(5, false);
        assertThat(rank).isEqualTo(Rank.THIRD);
    }

    @DisplayName("매칭 개수와 보너스 번호 여부로 4등을 찾는다.")
    @Test
    void findFourthRank() {
        Rank rank = Rank.valueOf(4, false);
        assertThat(rank).isEqualTo(Rank.FOURTH);
    }

    @DisplayName("매칭 개수와 보너스 번호 여부로 5등을 찾는다.")
    @Test
    void findFifthRank() {
        Rank rank = Rank.valueOf(3, false);
        assertThat(rank).isEqualTo(Rank.FIFTH);
    }

    @DisplayName("매칭 개수가 부족하면 낙첨이다.")
    @Test
    void findMissRank() {
        assertThat(Rank.valueOf(2, false)).isEqualTo(Rank.MISS);
        assertThat(Rank.valueOf(0, false)).isEqualTo(Rank.MISS);
        assertThat(Rank.valueOf(2, true)).isEqualTo(Rank.MISS);
    }
}
