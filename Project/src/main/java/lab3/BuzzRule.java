package lab3;

final class BuzzRule {
    private BuzzRule() {
    }

    static boolean matches(int number) {
        return number % 5 == 0;
    }
}