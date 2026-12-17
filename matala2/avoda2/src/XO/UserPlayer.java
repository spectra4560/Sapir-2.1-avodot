package XO;

import java.util.Scanner;

public class UserPlayer extends Player {
    private final Scanner scanner = new Scanner(System.in);

    public UserPlayer(Game.Players role, Game game) {
        super(role, game);
    }

    @Override
    public void run() {
        while (!game.isGameOver()) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                break;
            }

            synchronized (game) {
                if (game.isGameOver()) {
                    break;
                }

                if (game.getTurn() == role) {
                    if (game.getFreeCells().isEmpty()) {
                        System.out.println("Board is full");
                        game.setGameOver(true);
                        break;
                    }

                    int row, col;
                    while (true) {
                        System.out.println("Your turn (" + role.name() + "). Enter row (0-4) and col (0-4):");
                        row = scanner.nextInt();
                        col = scanner.nextInt();

                        if (row >= 0 && row < 5 && col >= 0 && col < 5
                                && game.gameBoard[row][col].equals(" ")) {
                            break;
                        }
                        System.out.println("Invalid or occupied cell, try again.");
                    }

                    String symbol = role.name();
                    game.setPlayerChoice(row, col, symbol);
                    game.printBoard();
                    System.out.println();

                    if (game.isWinner(symbol)) {
                        System.out.println("Player " + symbol + " won!");
                        game.setGameOver(true);
                    } else {
                        game.switchTurn();
                    }
                }
            }
        }
    }
}