package RACE;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Scanner input = new Scanner(System.in);
        Track track = new Track();

        System.out.println("Enter number of racers:");
        int num = input.nextInt();

        while (num <= 0) {
            System.out.println("Enter a positive number:");
            num = input.nextInt();
        }

        Thread[] threads = new Thread[num];

        // Create racers
        for (int i = 0; i < num; i++) {

            System.out.println("Enter speed for runner " + (i + 1) + ":");
            int speed = input.nextInt();

            while (speed <= 0) {
                System.out.println("Invalid speed! Enter again:");
                speed = input.nextInt();
            }

            Racer racer = new Racer(speed, track);
            threads[i] = new Thread(racer);
        }

        System.out.println("Race started!");

        // Start all racers
        for (int i = 0; i < num; i++) {
            threads[i].start();
        }

        // Wait for all racers to finish
        for (int i = 0; i < num; i++) {
            threads[i].join();
        }

        System.out.println("All racers finished!");

        input.close();
    }
}