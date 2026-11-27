//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 3.7

//Roubst file program
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

 class Task3_7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter filename to test (e.g., scores.txt or missing.txt): ");
        String fileName = input.nextLine();
        input.close();

        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Friendly notice: The file '" + fileName + "' does not exist.");
            System.out.println("Exiting safely without a crash.");
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {
            System.out.println("Contents of '" + fileName + "':");
            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Friendly notice: Could not open '" + fileName + "'. Exiting safely.");
        }
    }
}
