// Matric number: CIS/CSC/24/095
// Name: TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
// Task 2.6

// value Swapping
public class ValueSwapper {
    public static void main(String[] args) {
        int a = 10;
        int b = 25;

        System.out.println("Before swap: a = " + a + ", b = " + b);

        // Swapping process using a temporary third variable
        int temp = a; // Step 1: Save the value of 'a' into 'temp' (temp becomes 10)
        a = b;        // Step 2: Overwrite 'a' with the value of 'b' (a becomes 25)
        b = temp;     // Step 3: Put the saved 'temp' value into 'b' (b becomes 10)

        System.out.println("After swap:  a = " + a + ", b = " + b);
    }
}
