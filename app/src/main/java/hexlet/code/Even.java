package hexlet.code;

import java.util.Scanner;
import java.util.Random;

public class Even {
    public static void start() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Answer 'yes' if the number is even, otherwise answer 'no'.");
        for (int i = 0; i < 3; i++) {
            int n = random.nextInt();
            System.out.println("Question: "+n);
            System.out.print("Your answer: ");
            String answer = scanner.next();
            String correct = ((n&1)==1)?"no":"yes";

            if (answer.equals(correct))
            {
                System.out.println("Correct!");
            } else {
                System.out.println("'" + answer + "' is the wrong answer ;(. The correct answer was '"+correct+"'");
                Cli.tryAgain();
                return;
            }

            Cli.congratulations();
        }

    }
}
