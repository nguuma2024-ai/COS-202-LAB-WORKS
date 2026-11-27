// Matric number: CIS/CSC/24/095
// Name: TERPINE NGUUMA KENNETH
//Dept: COMPUTER SCIENCE
// Task 2.7

//sum three digit without loop
public class DigitSum {
    public static void main(String[] args) {
        int number = 345; // Example three-digit integer

        // Step 1: Extract the hundreds digit (345 / 100 = 3)
        int hundreds = number / 100;

        // Step 2: Extract the tens digit (345 / 10 = 34, then 34 % 10 = 4)
        int tens = (number / 10) % 10;

        // Step 3: Extract the units digit (345 % 10 = 5)
        int units = number % 10;

        // Step 4: Sum the components
        int sum = hundreds + tens + units;

        System.out.println("The sum of the digits of " + number + " is: " + sum);
    }
}

