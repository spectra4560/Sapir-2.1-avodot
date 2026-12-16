package stocks;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        StockServer stockServer = new StockServer();

        // עטיפה המשימה באובייקט
        StockUpdateThread updateTask = new StockUpdateThread(stockServer);
        Thread threadUpdater = new Thread(updateTask);
        threadUpdater.start();

        Thread tami = new Thread(new StockReaderThread("Tami Tan", stockServer));
        Thread tim = new Thread(new StockReaderThread("Tim Sroli", stockServer));
        Thread sima = new Thread(new StockReaderThread("Sima Dids", stockServer));
as

        tami.start();
        tim.start();
        sima.start();

        tami.join();
        tim.join();
        sima.join();
        threadUpdater.join();
    }

}
