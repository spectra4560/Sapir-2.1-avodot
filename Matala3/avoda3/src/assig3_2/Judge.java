package assig3_2;

public class Judge implements Runnable{
    GamePlay gamePlay;

    Judge(GamePlay gamePlay){
        this.gamePlay = gamePlay;
    }

    @Override
    public void run(){
        try {
            while(!Thread.interrupted()){
                gamePlay.makeCoinAvail(false);
                Thread.sleep(1000);
                gamePlay.makeCoinAvail(true);
                Thread.sleep(500);
            }
        }catch (InterruptedException e){}
    }
}
