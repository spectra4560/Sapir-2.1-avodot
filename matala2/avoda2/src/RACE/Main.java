package RACE;
import java.util.Scanner;


public class Main{


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Track track = new Track();
        System.out.print("Enter number of racers");
        int numOfRacers = input.nextInt();

        while (numOfRacers <= 0) {
            System.out.println("Invalid number of racers!");
            System.out.print("Enter number of racers:");
            numOfRacers = input.nextInt();
        }
        for (int i = 0; i < numOfRacers; i++) {
            int speed;
            do {
                System.out.print("Enter speed for racer" + (i + 1) + "(1-10)");
                speed = input.nextInt();
                    if (speed < 1 || speed > 10) {
                        System.out.println("invalid speed");
                    }
                Racer racer = new Racer(speed, track);
                Thread t = new Thread(racer);
                t.start();
            }
            input.close();
        }
    }
            }
        }
    }
}