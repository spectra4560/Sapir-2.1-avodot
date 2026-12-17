package XO;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose game mode:");
        System.out.println("1 - Self vs Self (2 computers)");
        System.out.println("2 - User vs Self");

        int choice = scanner.nextInt();

        if (choice == 1) {
            SelfGame game = new SelfGame();
            game.startGame();
        } else if (choice == 2) {
            UserGame game = new UserGame();
            game.startGame();
        } else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}