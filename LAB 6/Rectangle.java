//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 6.1

//Rectangle Class with private length and width
public class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double area() {
        return length * width;
    }

    public double perimeter() {
        return 2 * (length + width);
    }

    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(10.0, 5.0);
        Rectangle r2 = new Rectangle(7.5, 4.0);

        System.out.println("Rectangle 1 -> Length: " + r1.getLength() + ", Width: " + r1.getWidth());
        System.out.println("Area: " + r1.area() + ", Perimeter: " + r1.perimeter());

        System.out.println("\nRectangle 2 -> Length: " + r2.getLength() + ", Width: " + r2.getWidth());
        System.out.println("Area: " + r2.area() + ", Perimeter: " + r2.perimeter());
    }
}
