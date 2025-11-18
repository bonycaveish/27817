package id27817.q5;

import java.util.Scanner;

public class Attendance {
    public static final String STUDENT_ID = "27817";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Total present: ");
            int present = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Total sessions: ");
            int sessions = Integer.parseInt(sc.nextLine().trim());
            double pct = sessions == 0 ? 0.0 : ((double) present / sessions) * 100;
            String out = "AttendanceSummary | present=" + present + " sessions=" + sessions + " percent=" + String.format("%.2f", pct);
            System.out.println(out + " | " + STUDENT_ID);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " | " + STUDENT_ID);
        } finally {
            sc.close();
        }
    }
}
