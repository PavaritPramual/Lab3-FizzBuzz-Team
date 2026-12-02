package lab3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FizzRuleTest {
    @ParameterizedTest
    @ValueSource(ints = {3, 6, 15})
    void matchesMultiplesOfThree(int number) {
        assertTrue(FizzRule.matches(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 5, 100})
    void skipsNumbersThatAreNotMultiplesOfThree(int number) {
        assertFalse(FizzRule.matches(number));
    }
}
