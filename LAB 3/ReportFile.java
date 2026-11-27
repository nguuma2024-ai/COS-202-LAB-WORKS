//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 3.6

// A program that asks for five names and writes them, numbered, to names.txt.
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ReportFile {
   public static void main(String[] args) {
        Scanner consoleScanner = new Scanner(System.in);

        // Task 3.7: Wrap file writing in try-catch to gracefully handle permission/path errors
        try (PrintWriter writer = new PrintWriter(new FileWriter("names.txt"))) {
        for (int i = 1; i <= 5; i++) {
        System.out.print("Enter name " + i + ": ");
        String name = consoleScanner.nextLine();
        writer.println(i + ". " + name);
       }
        System.out.println("Success! All five names have been saved to names.txt.");

        } catch (IOException e) {
            System.out.println("Friendly Notice: Could not create or write to 'names.txt'. Check folder permissions.");
        } finally {
            consoleScanner.close();
        }
    }
}
