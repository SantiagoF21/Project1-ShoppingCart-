import java.util.ArrayList;

public class Catalog {

	private String name;
	private ArrayList<Item> catalogItems;
	
	public Catalog(String name) {
		this.name = name;
		catalogItems = new ArrayList<>();
	}
	
	public void add(Item item) {
		catalogItems.add(item);
	}
	
	public int size() {
		return catalogItems.size();
	}
	
	public Item get(int index) {
		return catalogItems.get(index);
	}
	
	public String getName() {
		return name;
	}
	
}
