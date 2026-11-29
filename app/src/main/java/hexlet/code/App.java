package hexlet.code;
import java.io.InvalidObjectException;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");
        Scanner scanner = new Scanner(System.in);
        Integer gameNumber = scanner.nextInt();
        Cli.getName();
        Game game;
        switch (gameNumber) {
            case 2:
                game = new Even();
                break;
            case 3:
                game = new Calc();
                break;
            default:
                return;
        }

        Engine.start(game);
    }
}
