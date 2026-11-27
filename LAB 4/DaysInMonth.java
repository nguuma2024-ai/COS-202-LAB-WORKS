//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 4.7

//  A program to reads a year and a month number and prints the number of days in the month, handling leap years.
import java.util.Scanner;
public class DaysInMonth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = scanner.nextInt();

        System.out.print("Enter month number (1 - 12): ");
        int month = scanner.nextInt();

        int days;
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                days = 31;
                System.out.println("Number of days: " + days);
                break;
            case 4: case 6: case 9: case 11:
                days = 30;
                System.out.println("Number of days: " + days);
                break;
            case 2:
                boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
                days = isLeap ? 29 : 28;
                System.out.println("Number of days: " + days);
                break;
            default:
                System.out.println("Error: Invalid month number. Enter a value between 1 and 12.");
        }

        scanner.close();
    }
}
