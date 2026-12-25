package assig3_2;

import java.util.concurrent.ThreadLocalRandom;

public class GamePlay {
    private boolean coin_available=false;
    private int rounds_counter=0;



    public synchronized void makeCoinAvail(boolean val){
        if(val){
            coin_available = true;
            notifyAll();
        }else{
            coin_available = false;
        }
    }

    public synchronized int flipcoin(){
            try {
                while(!coin_available){
                    if(rounds_counter >= 10){
                        return 0;
                    }
                    System.out.println(Thread.currentThread().getName()
                                        + " is waiting for coin");
                    wait();
                }
            }catch(InterruptedException e){}
            System.out.println(Thread.currentThread().getName()
                                + " is flipping coin");
            coin_available =false;
            rounds_counter++;
            int num = ThreadLocalRandom.current().nextInt(2);
            coin_available =true;
            notifyAll();
            return num;
    }


    public synchronized int getNumOfRounds(){
        return rounds_counter;
    }

















}
