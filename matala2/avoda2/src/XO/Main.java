package XO;

public class Main {
    public static void main(String[] args){
        Game game = new SelfGame();

        SelfPlayer PlayerX = new SelfPlayer(Game.Players.X, game);
        SelfPlayer PlayerO = new SelfPlayer(Game.Players.O, game);

    }
}
