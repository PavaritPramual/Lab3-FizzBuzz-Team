package lab3;

final class FizzRule {
    private FizzRule() {
    }

    static boolean matches(int number) {
        return number % 3 == 0;
    }
}
