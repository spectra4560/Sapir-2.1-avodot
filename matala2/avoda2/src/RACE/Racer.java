package Race.avoda2.src.RACE;

public class Racer implements Runnable{
    private static int globalId = 1;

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
            System.out.println("Runner"+id+"ran"+distance+"meters");
            try {
                Thread.sleep(100);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
        int place = track.racerFinished();
        if (place == 1) {
            System.out.println("Runner" + id + "finished 1st");
            System.out.println("Runner" + id + "finished 2nd");
            System.out.println("Runner" + id + "finished 3rd");
        }else
            System.out.println("Runner"+id+"finished"+place+"th");
    }
    @Override
    public void run(){
        go();
    }

}
