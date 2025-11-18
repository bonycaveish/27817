package id27817.q2;

import java.time.LocalDate;
import java.util.Scanner;

public class FlightBooking {
    public static final String STUDENT_ID = "27817";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Passenger name: ");
            String name = sc.nextLine().trim();
            System.out.print("Base fare: ");
            double baseFare = Double.parseDouble(sc.nextLine().trim());

            double taxes = baseFare * 0.12;
            double total = baseFare + taxes;

            String output = "Ticket | passenger=" + name + " fare=" + total + " issued=" + LocalDate.now();
            System.out.println(output + " | " + STUDENT_ID);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
