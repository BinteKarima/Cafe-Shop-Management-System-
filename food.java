package CafeShopManagementSystem;

	public class food extends FoodItem {

	    private int preparationTime;

	    public food(String id, String name, double price,
	                String category, int preparationTime) {

	        super(id, name, price, category);
	        this.preparationTime = preparationTime;
	    }

	    public int getPreparationTime() {
	        return preparationTime;
	    }

	    @Override
	    public String getDetails() {
	        return "Preparation Time: "
	                + preparationTime + " minutes";
	    }
	}