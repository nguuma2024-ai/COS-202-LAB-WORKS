//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 9.3

// program that Count the vowels, consonants, digits and spaces in a line of text.
import java.util.Scanner;

public class CharacterCount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first word: ");
        String word1 = scanner.next();
        System.out.print("Enter second word: ");
        String word2 = scanner.next();

        System.out.println("Equal: " + word1.equals(word2));
        System.out.println("Equal (ignoring case): " + word1.equalsIgnoreCase(word2));

        int comparison = word1.compareToIgnoreCase(word2);
        if (comparison < 0) {
            System.out.println("Alphabetically first: " + word1);
        } else if (comparison > 0) {
            System.out.println("Alphabetically first: " + word2);
        } else {
            System.out.println("Both words are in the same alphabetical position.");
        }

        scanner.close();
    }
}