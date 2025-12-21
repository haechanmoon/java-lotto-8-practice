package lotto.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import lotto.utils.Messages;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WinningNumbersTest {

    @DisplayName("당첨 번호 개수가 6개가 넘어가면 예외가 발생")
    @Test
    void 당첨번호_개수_확인() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 6, 7)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_WINNING_NUMBERS_OVER_COUNT);
    }

    @DisplayName("당첨 번호에 중복된 숫자가 있으면 예외가 발생한다.")
    @Test
    void 당첨번호_중복_확인() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 1, 3, 4, 5, 6)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_WINNING_NUMBER_DUPLICATED);
    }

    @DisplayName("당첨 번호가 범위를 벗어나면 예외가 발생한다.")
    @Test
    void 당첨번호_범위_확인() {
        assertThatThrownBy(() -> new WinningNumbers(List.of(1, 2, 3, 4, 5, 46)))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_NUBER_RANGE);
    }

    @DisplayName("특정 번호가 당첨 번호에 포함되어 있는지 확인한다.")
    @Test
    void 특정번호_당첨확인() {
        WinningNumbers winNum = new WinningNumbers(List.of(1, 2, 3, 4, 5, 6));

        assertThat(winNum.contains(1)).isTrue();
        assertThat(winNum.contains(7)).isFalse();
    }
}