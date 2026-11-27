//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 3.2

//A program that read Score and print average to one decimal place
import java.util.Scanner;

public class AverageScore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first test score: ");
        double score1 = scanner.nextDouble();

        System.out.print("Enter second test score: ");
        double score2 = scanner.nextDouble();

        System.out.print("Enter third test score: ");
        double score3 = scanner.nextDouble();

        double average = (score1 + score2 + score3) / 3.0;
        System.out.printf("The average score is: %.1f%n", average);

        scanner.close();
    }
}
