//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 3.5

// program that reads  and prints the sum, the largest value and the average.
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Task3_5 {
    public static void main(String[] args) {
        String fileName = "scores.txt";

        // Create scores.txt with ten integers
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("78 85 92 64 88 95 71 83 90 79");
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
            return;
        }

        // Read integers and print sum, largest, and average
        int sum = 0;
        int count = 0;
        int largest = Integer.MIN_VALUE;

        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNextInt()) {
                int score = scanner.nextInt();
                sum += score;
                count++;

                if (score > largest) {
                    largest = score;
                }
            }

            if (count > 0) {
                double average = (double) sum / count;
                System.out.println("Sum: " + sum);
                System.out.println("Largest value: " + largest);
                System.out.printf("Average: %.2f%n", average);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
