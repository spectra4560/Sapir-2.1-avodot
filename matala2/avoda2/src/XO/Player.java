package XO;

public abstract class Player implements Runnable{
    protected Game.Players role;
    protected Game game;

    public enum Role{
        X,
        O
    }

    public Player(Game.Players role, Game game){
        this.role = role;
        this.game = game;
    }

    @Override
    public void run(){}
}
