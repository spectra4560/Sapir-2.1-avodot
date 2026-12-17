package XO;

import java.util.ArrayList;
import java.util.Random;

public class SelfPlayer extends Player{
    private final Random rand = new Random();

    public SelfPlayer(Game.Players role, Game game){
        super(role,game);
    }

    @Override
    public void run() {
            while (!game.isGameOver()) {
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    break;
                }

                // נעילה על אובייקט ה-game כדי ששני השחקנים לא ישחקו יחד
                synchronized (game) {
                    if (game.isGameOver()) {
                        break;
                    }

                    if (game.getTurn() == role) {
                        ArrayList<Cell> free = game.getFreeCells();
                        if (free.isEmpty()) {
                            System.out.println("Board is full");
                            game.setGameOver(true);
                            break;
                        }

                        Cell chosen = free.get(rand.nextInt(free.size()));
                        String symbol = role.name(); // "X" או "O"
                        game.setPlayerChoice(chosen.row, chosen.col, symbol);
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
