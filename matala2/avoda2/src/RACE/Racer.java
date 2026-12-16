package RACE;

public class Racer implements Runnable{
    private static int globId = 1;

    private int id;
    private int speed;
    private Track track;

    public Racer(int speed,Track track){
        this.id = globalId;
        this.speed = speed;
        this.track = track;
    }
    public void go(){
        int distance = 0;
        while (distance < 100){
            distance += speed;
            if (distance > 100){
                distance = 100;
            }
            system.out.println("Runner"+id+"ran"+distance+"meters");
            try {
                thread.sleep(100)
            }catch (interruptedException e){
                e.printStackTrace();
            }
        }
        int place = track.racerFinished;
if (place == 1)
    system.out.println("Runner"+id+"finished 1st")
        system.out.println("Runner"+id+"finished 2nd")
        system.out.println("Runner"+id+"finished 3rd")
else
        system.out.println("Runner"+id+"finished"+place+"th")
    }
    @override
    public void run(){
        go();
    }

}
/ddd