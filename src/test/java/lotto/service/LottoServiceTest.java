package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.Lottos;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("구입 금액에 알맞은 개수의 로또를 발행한다.")
    @Test
    void createLottoCount() {
        int money = 8000;
        assertThat(lottoService.lottoCount(money)).isEqualTo(8);
    }

    @DisplayName("고정된 번호로 로또를 생성한다.")
    @Test
    void createLottosByFixedNumber() {
        Lottos lottos = lottoService.generateLottos(1, () -> List.of(1, 2, 3, 4, 5, 6));
        List<Lotto> lottoList = lottos.getLottos();

        assertThat(lottoList).hasSize(1);
        assertThat(lottoList.get(0).toString()).contains("1, 2, 3, 4, 5, 6");
    }

    @DisplayName("당첨 통계와 수익률을 정확히 계산한다.")
    @Test
    void calculateStatisticsAndRatio() {
        Lottos lottos = lottoService.generateLottos(1, () -> List.of(1, 2, 3, 4, 5, 6));
        WinningNumbers winningNumbers = new WinningNumbers(List.of(1, 2, 3, 7, 8, 9));
        int bonusNumber = 45;

        Map<Rank, Integer> result = lottoService.mapping(lottos, winningNumbers, bonusNumber);
        double ratio = lottoService.calculateRatio(1000, result);

        assertThat(result.get(Rank.FIFTH)).isEqualTo(1);
        assertThat(ratio).isEqualTo(500.0); // 5000 / 1000 * 100
    }
}
