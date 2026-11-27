//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 9.1

//program that Read a sentence and print its length, first and last characters, and the sentence in upper and lower case.
import java.util.Scanner;

public class Task9_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();

        System.out.println("Length: " + sentence.length());
        if (!sentence.isEmpty()) {
            System.out.println("First character: " + sentence.charAt(0));
            System.out.println("Last character: " + sentence.charAt(sentence.length() - 1));
        }
        System.out.println("Uppercase: " + sentence.toUpperCase());
        System.out.println("Lowercase: " + sentence.toLowerCase());

        scanner.close();
    }
}
