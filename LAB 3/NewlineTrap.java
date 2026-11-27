//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 3.3

//  A program to Read an integer then a full name with nextLine()
import java.util.Scanner;

public class NewlineTrap {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age (integer): ");
        int age = scanner.nextInt();

        // Fix: Consume the leftover newline character from nextInt()
        scanner.nextLine(); 

        System.out.print("Enter your full name: ");
        String fullName = scanner.nextLine();

        System.out.println("Name: " + fullName + " | Age: " + age);
        scanner.close();
    }
}
