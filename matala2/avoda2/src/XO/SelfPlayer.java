package XO;

public class SelfPlayer implements Runnable{



    @Override
    public void run(){
        while (!Thread.currentThread().isInterrupted()) {
            try {

                Thread.sleep(500);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
