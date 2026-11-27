//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 7.1

//: Simple methods 
public class Task7_1 {

    public static int cube(int n) {
        return n * n * n;
    }

    public static boolean isOdd(int n) {
        return n % 2 != 0;
    }

    public static int maxOfThree(int a, int b, int c) {
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Cube of 4: " + cube(4));
        System.out.println("Is 7 odd? " + isOdd(7));
        System.out.println("Is 12 odd? " + isOdd(12));
        System.out.println("Max of (15, 42, 27): " + maxOfThree(15, 42, 27));
    }
}
