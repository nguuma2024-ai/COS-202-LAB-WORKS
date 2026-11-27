//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 5.3

// program to Read n and print n factorial.
import java.util.Scanner;

public class FactorialAndpower {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a non-negative integer n: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Error: Please enter a non-negative integer.");
        } else {
            long factorial = 1;
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }

            long powerOfTwo = 1;
            for (int i = 1; i <= n; i++) {
                powerOfTwo *= 2;
            }

            System.out.println(n + "! = " + factorial);
            System.out.println("2^" + n + " = " + powerOfTwo);
        }

        scanner.close();
    }
}
