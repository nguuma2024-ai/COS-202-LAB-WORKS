//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 7.3

// A program that show Three overloaded area methods for a square, rectangle and circle.
public class Task7_3 {

    // Area of a square
    public static double area(double side) {
        return side * side;
    }

    // Area of a rectangle
    public static double area(double length, double width) {
        return length * width;
    }

    // Area of a circle (uses an int or boolean flag/different signature, 
    // or a distinct parameter list—here using double radius and boolean isCircle)
    public static double area(double radius, boolean isCircle) {
        if (isCircle) {
            return Math.PI * radius * radius;
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Square area (side = 5): " + area(5.0));
        System.out.println("Rectangle area (4 x 6): " + area(4.0, 6.0));
        System.out.printf("Circle area (radius = 3): %.2f%n", area(3.0, true));
    }
}
