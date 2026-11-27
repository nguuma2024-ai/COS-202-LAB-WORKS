//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 8.5

//Program that  Sort an array and search it with binary search. 
import java.util.Arrays;
import java.util.Scanner;

public class Task8_5 {
    public static int binarySearchWithCount(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            if (arr[mid] == target) {
                System.out.println("Comparisons made: " + comparisons);
                return mid;
            } else if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Comparisons made: " + comparisons);
        return -1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] data = {45, 12, 89, 33, 7, 64, 21, 90, 52, 18};

        Arrays.sort(data);
        System.out.println("Sorted Array: " + Arrays.toString(data));

        System.out.print("Enter a number to search for: ");
        int target = scanner.nextInt();

        int index = binarySearchWithCount(data, target);
        if (index != -1) {
            System.out.println("Found at index: " + index);
        } else {
            System.out.println("Not found in array.");
        }

        scanner.close();
    }
}
