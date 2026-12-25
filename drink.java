package CafeShopManagementSystem;


	public class drink extends FoodItem {

	    private String size;

	    public drink(String id, String name, double price,
	                 String category, String size) {

	        super(id, name, price, category);
	        this.size = size;
	    }

	    public String getSize() {
	        return size;
	    }

	    @Override
	    public String getDetails() {
	        return "Size: " + size;
	    }
	}