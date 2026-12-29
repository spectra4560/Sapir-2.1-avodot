package question3;

public class SlicerThread extends Thread {

    private SlicerMachine machine;

    public SlicerThread(SlicerMachine machine) {
        this.machine = machine;
    }

    @Override
    public void run() {
        try {
            while (!machine.isFinished()) {
                machine.sliceVegetables();
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}{
}
