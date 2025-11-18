package id27817.q3;

import java.util.Scanner;

public class TaxSystem {
    public static final String STUDENT_ID = "27817";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Salary: ");
            double salary = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Rate (e.g., 0.18): ");
            double rate = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Credits: ");
            double credits = Double.parseDouble(sc.nextLine().trim());

            double payable = (salary * rate) - credits;
            String out = "TaxRecord | salary=" + salary + " rate=" + rate + " payable=" + payable;
            System.out.println(out + " | " + STUDENT_ID);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
