package CafeShopManagementSystem;

	import java.util.ArrayList;

	public class order {

	    private String orderId;
	    private String date;
	    private customer customer;

	    private ArrayList<FoodItem> items;
	    private ArrayList<Integer> quantities;

	    public order(String orderId, String date, customer customer) {

	        this.orderId = orderId;
	        this.date = date;
	        this.customer = customer;

	        items = new ArrayList<>();
	        quantities = new ArrayList<>();
	    }

	    public void addItem(FoodItem item, int quantity) {

	        items.add(item);
	        quantities.add(quantity);
	    }

	    public String getOrderId() {
	        return orderId;
	    }

	    public String getDate() {
	        return date;
	    }

	    public customer getCustomer() {
	        return customer;
	    }

	    public ArrayList<FoodItem> getItems() {
	        return items;
	    }

	    public ArrayList<Integer> getQuantities() {
	        return quantities;
	    }

	    public double calculateTotal() {

	        double total = 0;

	        for (int i = 0; i < items.size(); i++) {

	            total += items.get(i).getPrice()
	                    * quantities.get(i);
	        }

	        return total;
	    }

	    public void displayOrder() {

	        System.out.println("\nOrder ID: " + orderId);
	        System.out.println("Date: " + date);
	        System.out.println("Customer: " + customer.getName());

	        System.out.println("\nOrdered Items:");

	        for (int i = 0; i < items.size(); i++) {

	            System.out.println(
	                    items.get(i).getName()
	                    + " x " + quantities.get(i)
	                    + " = Tk. "
	                    + items.get(i).getPrice()
	                    * quantities.get(i)
	            );
	        }

	        System.out.println("Total: Tk. " + calculateTotal());
	    }
	}