//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 9.7

// A program that reads a paragraph and prints a frequency table of the 26 letters, using an int[26] array.
import java.util.Scanner;

public class LaterFrequencyTable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a paragraph:");
        String paragraph = scanner.nextLine();

        int[] counts = new int[26];

        for (char c : paragraph.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                counts[c - 'a']++;
            }
        }

        System.out.println("\nLetter Frequency Table:");
        for (int i = 0; i < 26; i++) {
            char letter = (char) ('A' + i);
            System.out.printf("%c: %d%n", letter, counts[i]);
        }

        scanner.close();
    }
}