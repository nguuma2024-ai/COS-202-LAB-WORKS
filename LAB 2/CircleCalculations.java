// Matric number: CIS/CSC/24/095
// Name: TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
// Task 2.2

//a program to print the area and circumfeerence of a circle
public class CircleCalculations {
    public static void main(String[] args) {
        double radius = 7.5;

        // Area = π * r²
        double area = Math.PI * Math.pow(radius, 2);

        // Circumference = 2 * π * r
        double circumference = 2 * Math.PI * radius;

        // Print results
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area);
        System.out.println("Circumference: " + circumference);
    }
}
