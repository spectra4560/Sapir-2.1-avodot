package XO;

public class SelfGame extends Game {

    public SelfGame() {
        super();
    }

    public void startGame() {
        SelfPlayer playerX = new SelfPlayer(Players.X, this);
        SelfPlayer playerO = new SelfPlayer(Players.O, this);

        Thread t1 = new Thread(playerX, "Player-X");
        Thread t2 = new Thread(playerO, "Player-O");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}