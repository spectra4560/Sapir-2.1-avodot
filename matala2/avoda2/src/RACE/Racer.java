package RACE;

public class Racer implements Runnable {

    private static int globalId = 1;

    private int id;
    private int speed;
    private Track track;

    public Racer(int speed, Track track) {
        this.id = globalId++;
        this.speed = speed;
        this.track = track;
    }

    public void go() {
        int distance = 0;

        while (distance < 100) {
            distance += speed;

            if (distance > 100) {
                distance = 100;
            }

            System.out.println("Runner " + id + " ran " + distance + " meters");

            if (distance >= 100) {
                int place = track.racerFinished();

                if (place == 1) {
                    System.out.println("Runner " + id + " finished 1st");
                } else if (place == 2) {
                    System.out.println("Runner " + id + " finished 2nd");
                } else if (place == 3) {
                    System.out.println("Runner " + id + " finished 3rd");
                } else {
                    System.out.println("Runner " + id + " finished " + place + "th");
                }
            }
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    @Override
    public void run() {
        go();
    }
}