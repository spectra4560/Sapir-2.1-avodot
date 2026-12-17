package XO;

public abstract class Player implements Runnable {
    protected Game.Players role;
    protected Game game;

    public Player(Game.Players role, Game game) {
        this.role = role;
        this.game = game;
    }

    public Game.Players getRole() {
        return role;
    }
}