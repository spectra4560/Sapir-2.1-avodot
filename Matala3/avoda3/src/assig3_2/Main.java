package assig3_2;

public class Main {
    public static void main(String[] args){
        int score1,score2;

        GamePlay gamePlay = new GamePlay();
        Judge judge = new Judge(gamePlay);
        Gamer gamer1 = new Gamer(gamePlay);
        Gamer gamer2 = new Gamer(gamePlay);

        Thread thread1 = new Thread(gamer1, "Thread-1");
        Thread thread2 = new Thread(gamer2, "Thread-2");
        Thread thread3 = new Thread(judge, "Thread-3");
        thread1.start();
        thread2.start();
        thread3.start();

        try {
            thread1.join();
            thread2.join();
        }catch (InterruptedException e){}
        thread3.interrupt();

        score1 = gamer1.getScore();
        score2 = gamer2.getScore();
        if(score1 == score2){
            System.out.println("tie");
        }else if(score1 > score2){
            System.out.println("player 1 wins");
        }else{
            System.out.println("player 2 wins");
        }
    }}
