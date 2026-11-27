
//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 4.5

//Program that read three side lengths and decide whether they form a triangle 
import java.util.Scanner;
public class TriangleChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side 1: ");
        double a = scanner.nextDouble();

        System.out.print("Enter side 2: ");
        double b = scanner.nextDouble();

        System.out.print("Enter side 3: ");
        double c = scanner.nextDouble();

        // Check triangle inequality rule (and ensure positive sides)
        if (a > 0 && b > 0 && c > 0 && (a < b + c) && (b < a + c) && (c < a + b)) {
            if (a == b && b == c) {
                System.out.println("Valid triangle: Equilateral");
            } else if (a == b || b == c || a == c) {
                System.out.println("Valid triangle: Isosceles");
            } else {
                System.out.println("Valid triangle: Scalene");
            }
        } else {
            System.out.println("Not a valid triangle.");
        }

        scanner.close();
    }
}
