//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 9.5

// program that read a sentence and print the number of words, the longest word and each word on its own line.
import java.util.Scanner;

public class Word
 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("Number of words: 0");
            scanner.close();
            return;
        }

        String[] words = sentence.split("\\s+");
        String longestWord = "";

        System.out.println("Number of words: " + words.length);
        System.out.println("Words:");
        for (String word : words) {
            System.out.println(word);
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }
        System.out.println("Longest word: " + longestWord);

        scanner.close();
    }
}