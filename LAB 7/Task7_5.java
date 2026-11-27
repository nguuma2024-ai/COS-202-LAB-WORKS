//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 7.5

// program to Create MathUtil with isPrime, factorial, gcd and power 
class MathUtil {

    // 1. Checks if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // 2. Calculates the factorial of a non-negative integer
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // 3. Finds the Greatest Common Divisor (GCD) using the Euclidean algorithm
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // 4. Raises a base to an exponent (supports positive, zero, and negative exponents)
    public static double power(double base, int exponent) {
        if (exponent == 0) {
            return 1.0;
        }
        double result = 1.0;
        int absExp = Math.abs(exponent);
        
        for (int i = 0; i < absExp; i++) {
            result *= base;
        }
        
        return (exponent < 0) ? (1.0 / result) : result;
    }
}

// Public class matching the filename Task8_5.java
public class Task7_5 {
    public static void main(String[] args) {
        System.out.println("=== Testing isPrime ===");
        System.out.println("isPrime(1)   -> " + MathUtil.isPrime(1));    // false
        System.out.println("isPrime(2)   -> " + MathUtil.isPrime(2));    // true
        System.out.println("isPrime(17)  -> " + MathUtil.isPrime(17));   // true
        System.out.println("isPrime(25)  -> " + MathUtil.isPrime(25));   // false

        System.out.println("\n=== Testing factorial ===");
        System.out.println("factorial(0)  -> " + MathUtil.factorial(0)); // 1
        System.out.println("factorial(1)  -> " + MathUtil.factorial(1)); // 1
        System.out.println("factorial(5)  -> " + MathUtil.factorial(5)); // 120
        System.out.println("factorial(10) -> " + MathUtil.factorial(10));// 3628800

        System.out.println("\n=== Testing gcd ===");
        System.out.println("gcd(48, 18) -> " + MathUtil.gcd(48, 18));     // 6
        System.out.println("gcd(101, 10)-> " + MathUtil.gcd(101, 10));    // 1
        System.out.println("gcd(0, 15)  -> " + MathUtil.gcd(0, 15));      // 15
        System.out.println("gcd(-24, 36)-> " + MathUtil.gcd(-24, 36));    // 12

        System.out.println("\n=== Testing power ===");
        System.out.println("power(2, 3)  -> " + MathUtil.power(2, 3));    // 8.0
        System.out.println("power(5, 0)  -> " + MathUtil.power(5, 0));    // 1.0
        System.out.println("power(2, -2) -> " + MathUtil.power(2, -2));   // 0.25
        System.out.println("power(-3, 3) -> " + MathUtil.power(-3, 3));   // -27.0
    }
}
