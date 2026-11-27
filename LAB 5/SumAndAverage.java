//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 5.2

//Program to Print the count, sum, average, highest and lowest.
import java.util.Scanner;

public class SumAndAverage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int count = 0;
        double sum = 0;
        double highest = Double.NEGATIVE_INFINITY;
        double lowest = Double.POSITIVE_INFINITY;

        System.out.println("Enter marks (enter -1 to stop):");
        while (true) {
            double mark = scanner.nextDouble();
            if (mark == -1) {
                break;
            }
            sum += mark;
            count++;
            if (mark > highest) highest = mark;
            if (mark < lowest) lowest = mark;
        }

        if (count > 0) {
            double average = sum / count;
            System.out.println("Count: " + count);
            System.out.println("Sum: " + sum);
            System.out.printf("Average: %.2f%n", average);
            System.out.println("Highest: " + highest);
            System.out.println("Lowest: " + lowest);
        } else {
            System.out.println("No marks were entered.");
        }

        scanner.close();
    }
}
