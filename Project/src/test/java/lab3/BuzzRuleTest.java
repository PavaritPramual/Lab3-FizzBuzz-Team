package lab3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BuzzRuleTest {
    @ParameterizedTest
    @ValueSource(ints = {5, 10, 15})
    void matchesMultiplesOfFive(int number) {
        assertTrue(BuzzRule.matches(number));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 99})
    void skipsNumbersThatAreNotMultiplesOfFive(int number) {
        assertFalse(BuzzRule.matches(number));
    }
}