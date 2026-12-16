package XO;

import java.util.ArrayList;

public class SelfPlayer extends Player{
    Game game;
    private ArrayList<Cell> free = new ArrayList<>();

    public SelfPlayer(Game.Players role, Game game){
        super(role,game);
    }


    @Override
    public void run(){
        while (!Thread.currentThread().isInterrupted()) {
            try {
                free = game.getFreeCells();
                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
