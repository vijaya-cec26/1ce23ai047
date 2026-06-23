package com.example;
import java.util.Scanner;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total classes conducted: ");
        int totalClasses = sc.nextInt();
        System.out.print("Enter classes attended: ");
        int attendedClasses = sc.nextInt();
        double attendancePercentage = ((double) attendedClasses / totalClasses) * 100;
        System.out.printf("Attendance Percentage: %.2f%%\n", attendancePercentage);
        if (attendancePercentage >= 75) {
    		System.out.println("Eligible for exams.");
        } else if (attendancePercentage >= 50) {
    		System.out.println("Bring parents then write exam.");
        } else if (attendancePercentage >= 10) {
    		System.out.println("Get out of the college");
        } else {
   		 System.out.println("only god can help you");
        }
        sc.close();
    }
}

