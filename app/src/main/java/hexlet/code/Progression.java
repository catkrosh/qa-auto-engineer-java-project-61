package hexlet.code;

import java.util.Random;
public class Progression implements Game {
    @Override
    public String getRules() {
        return "What number is missing in the progression?";
    }

    @Override
    public String[] genRound() {
        Random random = new Random();
        int len = random.nextInt(5, 11);
        int n = random.nextInt(100);
        int m = random.nextInt(len);
        int step = random.nextInt(1, 5);
        String question = "";
        String correct = "";
        for (int i = 0; i < len; i++) {
            if (i == m) {
                question += "..";
                correct = String.valueOf(n);
            } else {
                question += n;
            }
            question += " ";
            n+=step;
        }


        String[] rv = {question, correct};
        return rv;
    }
}