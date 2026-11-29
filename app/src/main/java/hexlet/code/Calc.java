package hexlet.code;

import java.util.Random;

public class Calc implements Game {
    @Override
    public String getRules() {
        return "What is the result of the expression?";
    }

    @Override
    public String[] genRound() {
        Random random = new Random();
        int a = random.nextInt(100);
        int b = random.nextInt(100);
        int op = random.nextInt(3);
        String[] ops = {
            "+", "-", "*",
        };
        String opString = ops[op];

        int correct =
                switch (op) {
                    case 0 -> a + b;
                    case 1 -> a - b;
                    case 2 -> a * b;
                    default -> 0;
                };

        String[] rv = {String.format("%d %s %d", a, opString, b), String.valueOf(correct)};
        return rv;
    }
}
