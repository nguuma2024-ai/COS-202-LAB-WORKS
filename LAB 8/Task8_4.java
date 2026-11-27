//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 8.4

//program to implement bubble sort and selection sort. Test with sorted, reversed and random data. Compare with Arrays.sort.
import java.util.Arrays;
import java.util.Random;

public class Task8_4 {
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void testSorting(String label, int[] originalData) {
        System.out.println("--- " + label + " ---");
        
        int[] arr1 = Arrays.copyOf(originalData, originalData.length);
        long start = System.nanoTime();
        bubbleSort(arr1);
        long end = System.nanoTime();
        System.out.println("Bubble Sort time:    " + (end - start) + " ns");

        int[] arr2 = Arrays.copyOf(originalData, originalData.length);
        start = System.nanoTime();
        selectionSort(arr2);
        end = System.nanoTime();
        System.out.println("Selection Sort time: " + (end - start) + " ns");

        int[] arr3 = Arrays.copyOf(originalData, originalData.length);
        start = System.nanoTime();
        Arrays.sort(arr3);
        end = System.nanoTime();
        System.out.println("Arrays.sort time:    " + (end - start) + " ns\n");
    }

    public static void main(String[] args) {
        int size = 1000;
        int[] sorted = new int[size];
        int[] reversed = new int[size];
        int[] random = new int[size];
        Random rand = new Random();

        for (int i = 0; i < size; i++) {
            sorted[i] = i;
            reversed[i] = size - i;
            random[i] = rand.nextInt(10000);
        }

        testSorting("Sorted Data", sorted);
        testSorting("Reversed Data", reversed);
        testSorting("Random Data", random);
    }
}
