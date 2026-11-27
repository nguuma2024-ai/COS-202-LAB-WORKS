//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 8.3

//program that write indexOf for a linear search. Ask for a number and report its position or that it was not found.
import java.util.Scanner;

public class Task8_3 {
    public static int indexOf(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] data = {14, 27, 8, 42, 19, 3, 91, 55};

        System.out.print("Enter a number to search for: ");
        int target = scanner.nextInt();

        int index = indexOf(data, target);
        if (index != -1) {
            System.out.println("Number found at index: " + index);
        } else {
            System.out.println("Number was not found.");
        }

        scanner.close();
    }
}
