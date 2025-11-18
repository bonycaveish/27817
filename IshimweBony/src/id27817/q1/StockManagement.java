package id27817.q1;

import java.time.LocalDate;
import java.util.Scanner;

public class StockManagement {
    public static final String STUDENT_ID = "27817";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Product name: ");
            String pName = sc.nextLine().trim();
            System.out.print("Unit price: ");
            double price = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Quantity: ");
            int qty = Integer.parseInt(sc.nextLine().trim());

            double stockValue = price * qty;
            String report = "StockReport | product=" + pName + " totalItems=" + qty + " stockValue=" + stockValue + " date=" + LocalDate.now();

            System.out.println(report + " | " + STUDENT_ID);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
