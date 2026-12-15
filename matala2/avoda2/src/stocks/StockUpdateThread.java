package stocks;

import stocks.StockServer.Stock;

public class StockUpdateThread implements Runnable{
    private final StockServer server;

    public StockUpdateThread(StockServer server) {
        this.server = server;
    }


    @Override
    public void run(){
        for(int i=0; i<10; i++){
            try {
              for(Stock s: Stock.values()){
                  server.UpdateStock(s,0);
              }
                Thread.sleep(1000);
            }catch (InterruptedException e){
                System.out.println("An ERROR has accord");
                break;
            }
        }
    }
}
