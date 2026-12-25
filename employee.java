package CafeShopManagementSystem;

	public class employee extends user {

	    public employee(String id, String name, String phone) {
	        super(id, name, phone);
	    }

	    @Override
	    public void displayRole() {
	        System.out.println("Employee: " + getName());
	    }

	    public void takeOrder(order order) {
	        System.out.println("Order received successfully.");
	    }

	    public void serveItems(order order) {
	        System.out.println("Items are being served.");
	    }
	}