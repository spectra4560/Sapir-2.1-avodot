package question3;

public class SlicerMachine {
}

    private int cucumbers = 0;
    private int tomatoes = 0;
    private int onions = 0;

    private int preparedSalads = 0;
    private int maxSalads;

    public SlicerMachine(int maxSalads) {
        this.maxSalads = maxSalads;
    }

    public synchronized void addOneCucumber() throws InterruptedException {

        while (cucumbers >= 5 && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        cucumbers++;
        System.out.println("adding one cucumber to the machine");

        notifyAll();
    }

    public synchronized void addOneTomato() throws InterruptedException {

        while (tomatoes >= 3 && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        tomatoes++;
        System.out.println("adding one tomato to the machine");

        notifyAll();
    }

    public synchronized void addOneOnion() throws InterruptedException {

        while (onions >= 1 && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        onions++;
        System.out.println("adding one onion to the machine");

        notifyAll();
    }

    public synchronized void sliceVegetables() throws InterruptedException {

        while ((cucumbers < 5  tomatoes < 3  onions < 1)
                && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        cucumbers = 0;
        tomatoes = 0;
        onions = 0;

        preparedSalads++;

        System.out.println("== preparing one more salad ==");

        notifyAll();
    }

    public synchronized int getNumOfPreparedSalads() {
        return preparedSalads;
    }

    public synchronized boolean isFinished() {
        return preparedSalads >= maxSalads;
    }
}
public class CucumberThread extends Thread {

    private SlicerMachine machine;

    public CucumberThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isFinished()) {
                machine.addOneCucumber();
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}
/
        ?
        ?
        ?
        ?
public class SlicerMachine {

    private int cucumbers = 0;
    private int tomatoes = 0;
    private int onions = 0;

    private int preparedSalads = 0;
    private int maxSalads;

    public SlicerMachine(int maxSalads) {
        this.maxSalads = maxSalads;
    }

    public synchronized void addOneCucumber() throws InterruptedException {

        while (cucumbers >= 5 && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        cucumbers++;
        System.out.println("adding one cucumber to the machine");

        notifyAll();
    }

    public synchronized void addOneTomato() throws InterruptedException {

        while (tomatoes >= 3 && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        tomatoes++;
        System.out.println("adding one tomato to the machine");

        notifyAll();
    }

    public synchronized void addOneOnion() throws InterruptedException {

        while (onions >= 1 && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        onions++;
        System.out.println("adding one onion to the machine");

        notifyAll();
    }

    public synchronized void sliceVegetables() throws InterruptedException {

        while ((cucumbers < 5  tomatoes < 3  onions < 1)
                && preparedSalads < maxSalads) {
            wait();
        }

        if (preparedSalads >= maxSalads)
            return;

        cucumbers = 0;
        tomatoes = 0;
        onions = 0;

        preparedSalads++;

        System.out.println("== preparing one more salad ==");

        notifyAll();
    }

    public synchronized int getNumOfPreparedSalads() {
        return preparedSalads;
    }

    public synchronized boolean isFinished() {
        return preparedSalads >= maxSalads;
    }
}
?
        ?
        ?
        ?
        ?
public class CucumberThread extends Thread {

    private SlicerMachine machine;

    public CucumberThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isFinished()) {
                machine.addOneCucumber();
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}
?
        ?
        ?
        ?
public class TomatoesThread extends Thread {

    private SlicerMachine machine;

    public TomatoesThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isFinished()) {
                machine.addOneTomato();
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}