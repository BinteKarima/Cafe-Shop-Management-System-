package CafeShopManagementSystem;

	import java.io.*;
	import java.util.ArrayList;


public class FileManager {

    public void writeMenu(ArrayList<FoodItem> menu)
            throws IOException {

        BufferedWriter bw =
                new BufferedWriter(new FileWriter("menu.txt"));

        for (FoodItem f : menu) {
            bw.write(f.getItemId() + "|" + f.getName()
                    + "|" + f.getPrice());
            bw.newLine();
        }

        bw.flush();
        bw.close();
    }

    public void readMenu() throws IOException {

        BufferedReader br =
                new BufferedReader(new FileReader("menu.txt"));

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }

    public void writeOrder(order order) throws IOException {

        BufferedWriter bw =
                new BufferedWriter(
                        new FileWriter("orders.txt", true));

        bw.write(order.getOrderId() + "|"
                + order.getCustomer().getName() + "|"
                + order.calculateTotal());

        bw.newLine();
        bw.flush();
        bw.close();
    }

    public void readOrder() throws IOException {

        BufferedReader br =
                new BufferedReader(new FileReader("orders.txt"));

        String line;

        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }

        br.close();
    }
}