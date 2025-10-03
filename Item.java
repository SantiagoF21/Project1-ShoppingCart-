import java.text.NumberFormat;

public class Item {
	
	private String name;
	private double price;
	private int bulkQuantity;
	private double bulkPrice;
	private boolean hasBulkPrice;
	
	public Item(String name, double price) {
		isValidPrice(price);
		this.name = name;
		this.price = price;
		this.bulkQuantity = 0;
		this.bulkPrice = 0;
		this.hasBulkPrice = false;
	}
	
	public Item(String name, double price, int bulkQuantity, double bulkPrice) {
		isValidPrice(price);
		isValidBulkQuantity(bulkQuantity);
		isValidBulkPrice(bulkPrice);
		this.name = name;
		this.price = price;
		this.bulkQuantity = bulkQuantity;
		this.bulkPrice = bulkPrice;
		this.hasBulkPrice = true;
	}
	
	private boolean isValidPrice(double price) {
		if (price < 0)
			throw new IllegalArgumentException("The price of an item must be a non-negative number");
		return true;
	}
	
	private void isValidBulkQuantity(int bulkQuantity) {
		if (bulkQuantity < 0)
			throw new IllegalArgumentException("The quantity of an item must be a non-negative number");
	}
	
	private void isValidBulkPrice(double bulkPrice) {
		if (bulkPrice < 0)
			throw new IllegalArgumentException("The bulk price of an item must be a non-negative number");
	}
	
	public double priceFor(int quantity) {
		if (hasBulkPrice) {
			int bulkUnits = quantity / bulkQuantity;
			int remainingUnits = quantity % bulkQuantity;
			return bulkUnits * bulkPrice + remainingUnits * price;
		}
		return quantity * price;
	}
	
	@Override
	public String toString() {
		NumberFormat nf = NumberFormat.getCurrencyInstance();
		String itemInfo = name + ", " + nf.format(price);
		if (bulkPrice != 0)
			itemInfo += " (" + bulkQuantity + " for " + nf.format(bulkPrice) + ")";
		return itemInfo;
	}
	
}
