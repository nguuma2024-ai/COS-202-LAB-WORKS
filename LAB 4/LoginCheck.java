//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 4.6

// A program to read an attempt and print "Access granted" or "Access denied".
import java.util.Scanner;

public class LoginCheck {
    public static void main(String[] args) {
        String storedUser = "Kenneth";
        String storedPass = "CIS/CSC/24/095";

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter username: ");
        String inputUser = scanner.nextLine();

        System.out.print("Enter password: ");
        String inputPass = scanner.nextLine();

        if (storedUser.equals(inputUser) && storedPass.equals(inputPass)) {
            System.out.println("Access granted");
        } else {
            System.out.println("Access denied");
        }

        scanner.close();
    }
}
