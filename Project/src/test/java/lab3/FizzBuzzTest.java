package lab3;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {

    @ParameterizedTest
    @CsvSource({
        "1, 1",
        "3, Fizz",
        "5, Buzz",
        "15, FizzBuzz"
    })
    void formatsNumber(int number, String expected) {
        String actual = FizzBuzz.format(number);

        assertEquals(expected, actual);
    }

    @Test
    void mainShouldPrintOneToOneHundred() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;

        try (PrintStream capture =
                new PrintStream(output, true, StandardCharsets.UTF_8)) {
            System.setOut(capture);
            FizzBuzz.main(new String[0]);
        } finally {
            System.setOut(originalOut);
        }

        List<String> lines =
                output.toString(StandardCharsets.UTF_8).lines().toList();

        assertEquals(100, lines.size());

        for (int number = 1; number <= 100; number++) {
            assertEquals(
                    FizzBuzz.format(number),
                    lines.get(number - 1),
                    "Incorrect output for number " + number
            );
        }
    }
}