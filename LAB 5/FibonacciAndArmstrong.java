//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 5.8

//program to Print the first 20 Fibonacci numbers, and list the Armstrong numbers between 100 and 999  
public class FibonacciAndArmstrong{
    public static void main(String[] args) {
        // Part 1: Print the first 20 Fibonacci numbers
        System.out.println("First 20 Fibonacci numbers:");
        int count = 20;
        int first = 0, second = 1;

        for (int i = 1; i <= count; i++) {
            System.out.print(first + (i < count ? ", " : "\n"));
            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println(); // Blank line for spacing

        // Part 2: List Armstrong numbers between 100 and 999
        System.out.println("Armstrong numbers between 100 and 999:");
        for (int num = 100; num <= 999; num++) {
            int original = num;
            int sum = 0;

            while (original > 0) {
                int digit = original % 10;
                sum += (digit * digit * digit); // Cube the digit
                original /= 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }
    }
}
