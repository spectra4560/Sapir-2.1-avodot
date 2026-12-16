package XO;

public abstract class Player {
    private final Role role;

    public enum Role{
        X,
        O
    }

    public Player(Role r){
        this.role = r;
    }

}
