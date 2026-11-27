//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 8.8

//  A program that stores marks for five students in four courses in a 2D array and prints each student's total and average, and each course's average.
import java.util.Scanner;

public class Task8_8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int students = 5;
        int courses = 4;
        double[][] marks = new double[students][courses];

        for (int s = 0; s < students; s++) {
            System.out.println("Enter 4 course marks for Student " + (s + 1) + ":");
            for (int c = 0; c < courses; c++) {
                marks[s][c] = scanner.nextDouble();
            }
        }

        System.out.println("\n--- Student Results ---");
        for (int s = 0; s < students; s++) {
            double studentTotal = 0;
            for (int c = 0; c < courses; c++) {
                studentTotal += marks[s][c];
            }
            double studentAvg = studentTotal / courses;
            System.out.printf("Student %d -> Total: %.2f, Average: %.2f%n", (s + 1), studentTotal, studentAvg);
        }

        System.out.println("\n--- Course Averages ---");
        for (int c = 0; c < courses; c++) {
            double courseTotal = 0;
            for (int s = 0; s < students; s++) {
                courseTotal += marks[s][c];
            }
            double courseAvg = courseTotal / students;
            System.out.printf("Course %d -> Average: %.2f%n", (c + 1), courseAvg);
        }

        scanner.close();
    }
}
