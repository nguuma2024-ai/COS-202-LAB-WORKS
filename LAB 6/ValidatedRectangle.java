//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 6.3

//Validation
public class ValidatedRectangle {
    private double length;
    private double width;

    public ValidatedRectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if (length < 0) {
            System.out.println("Error: Length cannot be negative (" + length + "). Value rejected.");
        } else {
            this.length = length;
        }
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width < 0) {
            System.out.println("Error: Width cannot be negative (" + width + "). Value rejected.");
        } else {
            this.width = width;
        }
    }

    public static void main(String[] args) {
        ValidatedRectangle rect = new ValidatedRectangle(8.0, 4.0);
        System.out.println("Initial -> Length: " + rect.getLength() + ", Width: " + rect.getWidth());

        // Test setters with invalid negative values
        rect.setLength(-15.0);
        rect.setWidth(-3.5);

        System.out.println("After invalid attempts -> Length: " + rect.getLength() + ", Width: " + rect.getWidth());
    }
}
