//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 8.7

//program that Read a 3 by 3 matrix. Print it, the sum of each row, the sum of each column and the sum of the main diagonal.
import java.util.Scanner;

public class Task8_7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matrix = new int[3][3];

        System.out.println("Enter 9 integers for the 3x3 matrix:");
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                matrix[r][c] = scanner.nextInt();
            }
        }

        System.out.println("\nMatrix:");
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(matrix[r][c] + "\t");
            }
            System.out.println();
        }

        // Row sums
        for (int r = 0; r < 3; r++) {
            int rowSum = 0;
            for (int c = 0; c < 3; c++) {
                rowSum += matrix[r][c];
            }
            System.out.println("Sum of row " + (r + 1) + ": " + rowSum);
        }

        // Column sums
        for (int c = 0; c < 3; c++) {
            int colSum = 0;
            for (int r = 0; r < 3; r++) {
                colSum += matrix[r][c];
            }
            System.out.println("Sum of column " + (c + 1) + ": " + colSum);
        }

        // Main diagonal sum
        int diagSum = 0;
        for (int i = 0; i < 3; i++) {
            diagSum += matrix[i][i];
        }
        System.out.println("Sum of main diagonal: " + diagSum);

        scanner.close();
    }
}
