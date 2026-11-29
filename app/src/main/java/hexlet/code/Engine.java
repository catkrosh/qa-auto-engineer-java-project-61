package hexlet.code;

import java.util.Scanner;

public class Engine {
    public static void start(Game game) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(game.getRules());
        for (int i = 0; i < 3; i++) {
            String[] round = game.genRound();
            String question = round[0];
            String correct = round[1];

            System.out.println("Question: " + question);
            System.out.print("Your answer: ");
            String answer = scanner.next();

            if (answer.equals(correct)) {
                System.out.println("Correct!");
            } else {
                System.out.println(
                        "'"
                                + answer
                                + "' is the wrong answer ;(. The correct answer was '"
                                + correct
                                + "'");
                Cli.tryAgain();
                return;
            }
        }

        Cli.congratulations();
    }
}
