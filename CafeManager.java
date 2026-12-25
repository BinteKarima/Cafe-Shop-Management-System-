package CafeShopManagementSystem;

	import java.util.ArrayList;
	import java.io.IOException;
	public class CafeManager {

	    private ArrayList<FoodItem> menu = new ArrayList<>();
	    private ArrayList<order> orders = new ArrayList<>();
	    private FileManager fm = new FileManager();

	    public void addItem(FoodItem f) throws IOException {
	        menu.add(f);
	        fm.writeMenu(menu);
	    }

	    public void updateItem(String id, String name, double price)
	            throws IOException {
	        FoodItem f = searchItem(id);
	        if (f != null) {
	            f.setName(name);
	            f.setPrice(price);
	            fm.writeMenu(menu);
	        }
	    }

	    public void removeItem(String id) throws IOException {
	        FoodItem f = searchItem(id);
	        if (f != null) {
	            menu.remove(f);
	            fm.writeMenu(menu);
	        }
	    }

	    public FoodItem searchItem(String id) {
	        for (FoodItem f : menu)
	            if (f.getItemId().equals(id))
	                return f;
	        return null;
	    }

	    public void displayMenu() {
	        for (FoodItem f : menu)
	            f.displayItem();
	    }

	    public void placeOrder(order o) throws IOException {
	        orders.add(o);
	        o.displayOrder();
	        fm.writeOrder(o);
	    }

	    public void showSavedMenu() throws IOException {
	        fm.readMenu();
	    }

	    public void showSavedOrders() throws IOException {
	        fm.readOrder();
	    }

	    public void showDailySales(String date) {
	        double total = 0;
	        for (order o : orders)
	            if (o.getDate().equals(date))
	                total += o.calculateTotal();

	        System.out.println("Daily Sales: " + total);
	    }
	}