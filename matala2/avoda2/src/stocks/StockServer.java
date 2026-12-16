package stocks;

import java.util.Random;
import java.security.InvalidParameterException;

public class StockServer {
	
	private int microsoftValue = 220;
	private int appleValue = 110;
	private int googleValue = 1512;

	public void up() {
	}

	public enum Stock {
		MICROSOFT,
		APPLE,
		GOOGLE
	}	
	
	public synchronized int GetStock(Stock stock) {
		switch(stock) {
		case MICROSOFT:
			return microsoftValue;
		case APPLE:
			return appleValue;
		case GOOGLE:
			return googleValue;
		default:
			throw new InvalidParameterException("no such stock type");
		}
	}

	public synchronized void UpdateStock(Stock stock, int value){
		Random rand = new Random();
		int num = rand.nextInt(401) + 100;
		switch(stock) {
			case MICROSOFT:
				microsoftValue = num;
				break;
			case APPLE:
				appleValue = num;
				break;
			case GOOGLE:
				googleValue = num;
				break;
			default:
				throw new InvalidParameterException("no such stock type");
		}
	}
	
}

