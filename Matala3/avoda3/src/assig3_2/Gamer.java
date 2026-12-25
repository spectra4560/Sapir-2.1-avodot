package assig3_2;

public class Gamer implements Runnable{
    private int goodFlipsCounter=0;
    GamePlay gamePlay;

    Gamer(GamePlay gamePlay){
        this.gamePlay = gamePlay;
    }

    public void play(){
        try {
            while(!Thread.interrupted() && gamePlay.getNumOfRounds() <= 10){
                goodFlipsCounter += gamePlay.flipcoin();
                Thread.currentThread().sleep(1000);
            }
        }catch (InterruptedException e){}
    }

    public int getScore(){
        return goodFlipsCounter;
    }

    @Override
    public void run(){
        play();
    }
}
