package hexlet.code;

import java.util.List;
import java.util.Random;
public class Prime implements Game {
    @Override
    public String getRules() {
        return "Answer 'yes' if given number is prime. Otherwise answer 'no'.";
    }

    @Override
    public String[] genRound() {
        Random random = new Random();

        List<Integer> primes = List.of(
                2, 3, 5, 7, 11, 13, 17, 19, 23, 29,
                31, 37, 41, 43, 47, 53, 59, 61, 67, 71,
                73, 79, 83, 89, 97
        );

        int n = random.nextInt(100);

        String[] rv = {String.valueOf(n), primes.contains(n)?"yes":"no"};
        return rv;
    }
}