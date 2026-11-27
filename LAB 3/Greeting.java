//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 3.1

// A program to ask and print both firstname and lastname
import java.util.Scanner;

public class Greeting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("firstName: ");
        String firstName = scanner.next();

        System.out.print("lastName: ");
        String lastName = scanner.next();

        System.out.println("Welcome, " + lastName + ", " + firstName);
        scanner.close();
    }
}
