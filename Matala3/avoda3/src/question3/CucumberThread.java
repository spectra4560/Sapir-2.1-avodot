package question3;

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
}
