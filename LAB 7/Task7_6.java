//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 7.6

// recursive methods for the sum of the first n integers, the power of a number, and reversing a string
public class Task7_6 {

    public static int sumFirstN(int n) {
        if (n <= 0) {
            return 0;
        }
        return n + sumFirstN(n - 1);
    }

    public static double power(double base, int exp) {
        if (exp == 0) {
            return 1;
        }
        if (exp < 0) {
            return 1.0 / power(base, -exp);
        }
        return base * power(base, exp - 1);
    }

    public static String reverseString(String str) {
        if (str.isEmpty()) {
            return str;
        }
        return reverseString(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        System.out.println("Sum of first 10 integers: " + sumFirstN(10));
        System.out.println("2 to the power of 5: " + power(2, 5));
        System.out.println("Reverse of 'recursion': " + reverseString("recursion"));
    }
}
