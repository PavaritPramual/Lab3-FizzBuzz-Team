package lab3;

public final class FizzBuzz {
    private FizzBuzz() {
    }

    public static String format(int number) {
        if (FizzRule.matches(number) && BuzzRule.matches(number)){
            return "FizzBuzz";
        }

        if (FizzRule.matches(number)){
            return "Fizz";
        }

        if (BuzzRule.matches(number)){
            return "Buzz";
        }

        return String.valueOf(number);
    }

    public static void main(String[] args) {
        for (int number = 1; number <= 100; number++) {
            System.out.println(format(number));
        }
    }
}