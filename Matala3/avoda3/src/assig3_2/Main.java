package assig3_2;

public class Main {
    GamePlay gamePlay = new GamePlay();
    Gamer gamer1 = new Gamer(gamePlay);
    Gamer gamer2 = new Gamer(gamePlay);

    Thread thread1 = new Thread(gamer1, "Thread-1");
    Thread thread2 = new Thread(gamer2, "Thread-2");


}
