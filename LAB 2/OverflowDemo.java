// Matric number: CIS/CSC/24/095
// Name: TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
// Task 2.5 

//  A program to Print Integer.MAX_VALUE + 1, then repeat using long.
public class OverflowDemo {
    public static void main(String[] args) {
        // 1. Using standard int
        int maxInt = Integer.MAX_VALUE;
        int overInt = maxInt + 1;
        
        System.out.println("Integer.MAX_VALUE:     " + maxInt);
        System.out.println("Integer.MAX_VALUE + 1: " + overInt);
        System.out.println();

        // 2. Using long to prevent the int overflow
        long maxIntAsLong = (long) maxInt;
        long safeLong = maxIntAsLong + 1;

        System.out.println("Using long instead:");
        System.out.println("Integer.MAX_VALUE + 1: " + safeLong);
    }
}
