package stocks;

import java.util.Random;

public class StockReaderThread implements Runnable{
    String name;
    private final StockServer stockServer;
    private final Random rand = new Random();

    public StockReaderThread(String name, StockServer stockServer){
        this.name = name;
        this.stockServer = stockServer;
    }

    @Override
    public void run(){
        for(int i=0; i<10; i++){
            int stockChoice = rand.nextInt(3)+1;
            int price;
            switch (stockChoice){
                case 1:
                    price = stockServer.GetStock(StockServer.Stock.MICROSOFT);
                    System.out.println("Name: " + name + ", MICROSOFT Stock: " + price + " USD");
                    break;
                case 2:
                    price = stockServer.GetStock(StockServer.Stock.GOOGLE);
                    System.out.println("Name: " + name + ", GOOGLE Stock: " + price + " USD");
                    break;
                case 3:
                    price = stockServer.GetStock(StockServer.Stock.APPLE);
                    System.out.println("Name: " + name + ", APPLE Stock: " + price + " USD");
                    break;
                default:
                    break;
            }
            int sleep = rand.nextInt(3)+1;
            try {
                Thread.sleep(sleep*1000);
            }catch (InterruptedException e){
                break;
            }
        }
    }

}
