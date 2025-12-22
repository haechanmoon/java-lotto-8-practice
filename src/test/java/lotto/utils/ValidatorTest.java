package lotto.utils;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ValidatorTest {

    @Test
    @DisplayName("입력값이 빈칸일 때 [ERROR] 출력되는지")
    void 입력값이_빈값일_때() {
        String input = "";

        assertThatThrownBy(() -> Validator.validateIsEmpty(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_IS_BLANK);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1f", "10.1", "10o0"})
    @DisplayName("입력값이 숫자가 아닐 때 [ERROR] 출력되는지")
    void 입력값이_숫자가_아닐_때(String input) {
        assertThatThrownBy(() -> Validator.validateIsNotDigit(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(Messages.ERROR_IS_NOT_DIGIT);
    }


}