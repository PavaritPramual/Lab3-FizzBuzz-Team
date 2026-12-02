package lab3;

public final class FizzBuzz {
    private FizzBuzz() {
    }

    public static String format(int number) {
        if (FizzRule.matches(number)){
            return "Fizz";
        }
        return String.valueOf(number);
    }
}