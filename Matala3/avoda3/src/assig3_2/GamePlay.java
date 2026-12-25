package assig3_2;

import java.util.concurrent.ThreadLocalRandom;

public class GamePlay {
    private boolean coin_available=false;
    private int rounds_counter=0;



    public void makeCoinAvail(boolean val){
        if(coin_available){
            notifyAll();
        }
    }

    public synchronized int flipcoin(){
        if(!coin_available){
            try {
                while(!coin_available){
                    System.out.println(Thread.currentThread().getName()
                                        + " is waiting for coin");
                    wait();
                }
            }catch(InterruptedException e){}
        }else{
            System.out.println(Thread.currentThread().getName()
                                + " is flipping coin");
            coin_available =false;
            rounds_counter++;
            int num = ThreadLocalRandom.current().nextInt(2);
            coin_available =true;
            notifyAll();
            return num;
        }
        return 0;
    }


    public synchronized int getNumOfRounds(){
        return rounds_counter;
    }

















}
