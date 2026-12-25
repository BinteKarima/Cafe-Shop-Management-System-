package CafeShopManagementSystem;

	public abstract class FoodItem {

	    private String itemId;
	    private String name;
	    private double price;
	    private String category;

	    public FoodItem(String itemId, String name,
	                    double price, String category) {

	        this.itemId = itemId;
	        this.name = name;
	        this.price = price;
	        this.category = category;
	    }

	    public String getItemId() {
	        return itemId;
	    }

	    public String getName() {
	        return name;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public String getCategory() {
	        return category;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	    public abstract String getDetails();

	    public void displayItem() {
	        System.out.println(
	                itemId + " | " + name
	                + " | " + category
	                + " | Tk. " + price
	                + " | " + getDetails()
	        );
	    }
	}