package id27817.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Payroll {
    public static final String STUDENT_ID = "27817";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Basic pay: ");
            double basic = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Transport allowance: ");
            double transport = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Housing allowance: ");
            double housing = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Loan deduction: ");
            double loan = Double.parseDouble(sc.nextLine().trim());

            double gross = basic + transport + housing;
            double rssb = basic * 0.05;
            double paye = basic * 0.15;
            double net = gross - (rssb + paye + loan);

            String out = "Payslip | gross=" + gross + " rssb=" + rssb + " paye=" + paye + " net=" + net + " date=" + LocalDate.now();
            System.out.println(out + " | " + STUDENT_ID);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
