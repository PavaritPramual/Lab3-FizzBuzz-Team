package lab3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {

    @ParameterizedTest
    @CsvSource({
        "1, 1"
    })
    void formatsNumber(int number, String expected) {
        String actual = FizzBuzz.format(number);

        assertEquals(expected, actual);
    }
}