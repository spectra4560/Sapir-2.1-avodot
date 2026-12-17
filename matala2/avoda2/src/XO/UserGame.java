package XO;

public class UserGame extends Game {

    public UserGame() {
        super();
    }

    public void startGame() {
        UserPlayer playerX = new UserPlayer(Players.X, this);
        SelfPlayer playerO = new SelfPlayer(Players.O, this);

        Thread t1 = new Thread(playerX, "User-X");
        Thread t2 = new Thread(playerO, "Self-O");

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