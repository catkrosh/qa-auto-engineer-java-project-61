package hexlet.code;

import java.util.Random;
public class GCD implements Game {
    @Override
    public String getRules() {
        return "Find the greatest common divisor of given numbers.";
    }

    @Override
    public String[] genRound() {
        Random random = new Random();
        int a = random.nextInt(100);
        int b = random.nextInt(100);

        String[] rv = {String.format("%d %d", a, b), String.valueOf(gcd(a, b))};
        return rv;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
