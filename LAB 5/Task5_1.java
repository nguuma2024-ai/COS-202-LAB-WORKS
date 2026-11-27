//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 5.1

// program that Print the numbers 1 to 20, then ten numbers from 20 down to 2. 
public class Task5_1 {
    public static void main(String[] args) {
        System.out.println("Numbers 1 to 20:");
        for (int i = 1; i <= 20; i++) {
            System.out.print(i + " ");
        }

        System.out.println("\n\nEven numbers from 20 down to 2:");
        for (int i = 20; i >= 2; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
