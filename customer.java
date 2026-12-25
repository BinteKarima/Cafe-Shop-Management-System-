package CafeShopManagementSystem;

	public class customer extends user {


    public customer(String id, String name, String phone) {
        super(id, name, phone);
    }

    @Override
    public void displayRole() {
        System.out.println("Customer: " + getName());
    }

    public void viewMenu(CafeManager cafe) {
        cafe.displayMenu();
    }
}
