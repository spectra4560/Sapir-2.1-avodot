package question3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Please Type How Many Salads To Prepare:");

        int num = scanner.nextInt();

        System.out.println("Preparing " + num + " Salads...");

        SlicerMachine machine = new SlicerMachine(num);

        CucumberThread cucumber = new CucumberThread(machine);
        TomatoesThread tomatoes = new TomatoesThread(machine);
        OnionThread onion = new OnionThread(machine);
        SlicerThread slicer = new SlicerThread(machine);

        cucumber.start();
        tomatoes.start();
        onion.start();
        slicer.start();

        try {
            cucumber.join();
            tomatoes.join();
            onion.join();
            slicer.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Done");

        scanner.close();
    }
}{
}
