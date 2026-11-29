package hexlet.code;

import java.util.Scanner;

public class Cli {
    public static String userName;

    public static void getName() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Brain Games!");
        System.out.print("May I have your name? ");
        userName = scanner.next();
        System.out.println("Hello, " + userName + "!");
    }

    public static void tryAgain() {
        System.out.println("Let's try again, " + userName + "!");
    }

    public static void congratulations() {
        System.out.println("Congratulations, " + userName + "!");
    }
}
