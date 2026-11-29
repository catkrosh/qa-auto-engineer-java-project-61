package hexlet.code;
import java.io.InvalidObjectException;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("4 - GCD");
        System.out.println("5 - Progression");
        System.out.println("6 - Prime");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
        Scanner scanner = new Scanner(System.in);
        Integer gameNumber = scanner.nextInt();
        Game game;
        switch (gameNumber) {
            case 1:
                Cli.getName();
                return;
            case 2:
                game = new Even();
                break;
            case 3:
                game = new Calc();
                break;
            case 4:
                game = new GCD();
                break;
            case 5:
                game = new Progression();
                break;
            case 6:
                game = new Prime();
                break;
            default:
                return;
        }
        Cli.getName();
        Engine.start(game);
    }
}
