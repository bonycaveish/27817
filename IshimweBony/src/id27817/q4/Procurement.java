package id27817.q4;

import java.time.LocalDate;
import java.util.Scanner;

public class Procurement {
    public static final String STUDENT_ID = "27817";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Invoice amount: ");
            double amt = Double.parseDouble(sc.nextLine().trim());

            String out = "ProcurementReport | invoiceAmount=" + amt + " date=" + LocalDate.now();
            System.out.println(out + " | " + STUDENT_ID);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
