//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 7.7

// A program that use isPalindrome(int n) and use it to print all palindromic numbers from 100 to 999.
public class Task7_7 {

    public static boolean isPalindrome(int n) {
        if (n < 0) return false;
        
        int original = n;
        int reversed = 0;

        while (n > 0) {
            int digit = n % 10;
            reversed = (reversed * 10) + digit;
            n /= 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        System.out.println("Palindromic numbers from 100 to 999:");
        int count = 0;

        for (int i = 100; i <= 999; i++) {
            if (isPalindrome(i)) {
                System.out.print(i + " ");
                count++;
                if (count % 10 == 0) {
                    System.out.println(); // New line every 10 numbers
                }
            }
        }
    }
}
