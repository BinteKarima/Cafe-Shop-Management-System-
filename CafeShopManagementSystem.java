package CafeShopManagementSystem;

import java.io.IOException;

public class CafeShopManagementSystem {

    public static void main(String[] args) throws IOException {

        CafeManager cafe = new CafeManager();

        manager m = new manager("M01", "Rahim", "01700");
        employee e = new employee("E01", "Mahir", "01800");
        customer c = new customer("C01", "Kairma", "01900");


        food f1 = new food("F01", "Burger", 250, "Food", 15);

        drink d1 = new drink("D01", "Coffee", 120, "Drink", "Medium");

        food f2 = new food("F02", "Cake", 150, "Food", 10);

        System.out.println("===== CAFE SHOP =====");


        m.addItem(cafe, f1);
        m.addItem(cafe, d1);
        m.addItem(cafe, f2);


        System.out.println("\n===== MENU =====");

        c.viewMenu(cafe);

        

        order o = new order("O01", "2026-12-07", c);

        o.addItem(cafe.searchItem("F01"), 2);
        o.addItem(cafe.searchItem("D01"), 1);
        o.addItem(cafe.searchItem("F02"), 3);

    

        System.out.println("\n===== ORDER =====");

        e.takeOrder(o);

        cafe.placeOrder(o);

        e.serveItems(o);


        System.out.println("\n===== DAILY SALES =====");

        cafe.showDailySales("2026-12-07");


        System.out.println("\n===== SAVED MENU =====");

        cafe.showSavedMenu();

        
        System.out.println("\n===== SAVED ORDERS =====");

        cafe.showSavedOrders();
    }
}

		   