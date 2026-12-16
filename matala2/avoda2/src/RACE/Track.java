package Race.avoda2.src.RACE;

public class Track {

    private int finishedRacers;

    public Track(){
        finishedRacers = 0;
    }
    public synchronized int racerFinished(){
        finishedRacers++;
        return finishedRacers;
    }
}

