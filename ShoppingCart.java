import java.util.ArrayList;

public class ShoppingCart {

	private ArrayList<ItemOrder> shoppingCart;
	private boolean discount;
	
	public ShoppingCart() {
		shoppingCart = new ArrayList<>();
	}
	
	public void add(ItemOrder itemOrder) {
		for (int i = 0; i < shoppingCart.size(); i++) {
			if (shoppingCart.get(i).getItem().equals(itemOrder.getItem())) {
				shoppingCart.set(i, itemOrder);
			}
		}
		shoppingCart.add(itemOrder);
	}
	
	public void setDiscount(boolean value) {
		discount = value;
	}
	
	public double getTotal() {
		double totalCost = 0;
		for (int i = 0; i < shoppingCart.size(); i++) {
			totalCost += shoppingCart.get(i).getPrice();
		}
		return (discount) ? totalCost * 0.9 : totalCost;
	}
	
}
