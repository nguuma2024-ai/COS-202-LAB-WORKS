//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 9.6

//A program that check email validity
import java.util.Scanner;

public class EmailCheck {
    public static boolean isValidEmail(String email) {
        if (email == null || email.contains(" ")) {
            return false;
        }

        int firstAt = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');

        // Ensure exactly one '@' and it is not the first character
        if (firstAt <= 0 || firstAt != lastAt) {
            return false;
        }

        // Check for a dot after the '@' (and not immediately after or at the very end)
        int dotAfterAt = email.indexOf('.', firstAt);
        return dotAfterAt > firstAt + 1 && dotAfterAt < email.length() - 1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an email address: ");
        String input = scanner.nextLine();

        System.out.println("Valid email: " + isValidEmail(input));
        scanner.close();
    }
}