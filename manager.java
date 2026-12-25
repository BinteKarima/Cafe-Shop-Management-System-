package CafeShopManagementSystem;


import java.io.IOException;

public class manager extends employee {

    public manager(String id, String name, String phone) {
        super(id, name, phone);
    }

    @Override
    public void displayRole() {
        System.out.println("Manager: " + getName());
    }

    public void addItem(CafeManager cafe, FoodItem item)
            throws IOException {
        cafe.addItem(item);
    }

    public void updateItem(CafeManager cafe, String id,
            String name, double price) throws IOException {
        cafe.updateItem(id, name, price);
    }

    public void removeItem(CafeManager cafe, String id)
            throws IOException {
        cafe.removeItem(id);
    }
}
