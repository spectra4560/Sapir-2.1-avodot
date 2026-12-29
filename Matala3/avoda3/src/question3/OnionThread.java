package question3;

public class OnionThread extends Thread{


        private SlicerMachine machine;

        public OnionThread(SlicerMachine machine) {
            this.machine = machine;
        }

        @Override
        public void run() {
            try {
                while (!machine.isFinished()) {
                    machine.addOneOnion();
                }
            } catch (InterruptedException e) {
                interrupt();
            }
        }
    }
}
