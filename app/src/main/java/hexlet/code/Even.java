package hexlet.code;

import java.util.Random;

public class Even implements Game{

    @Override
    public String getRules() {
        return "Answer 'yes' if the number is even, otherwise answer 'no'.";
    }

    @Override
    public String[] genRound() {
        Random random = new Random();
        int n = random.nextInt();
        String correct = ((n&1)==1)?"no":"yes";

        String[] rv = {String.valueOf(n), String.valueOf(correct)};
        return rv;
    }

}
