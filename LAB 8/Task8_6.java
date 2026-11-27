//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 8.6

//pragram to Generate 60 random dice throws and use a counting array to print how many times each face occurred.
import java.util.Random;

public class Task8_6 {
    public static void main(String[] args) {
        Random rand = new Random();
        // Index 1 to 6 will represent dice faces 1 to 6
        int[] counts = new int[7]; 

        for (int i = 0; i < 60; i++) {
            int roll = rand.nextInt(6) + 1;
            counts[roll]++;
        }

        System.out.println("Dice Throw Frequencies (60 rolls):");
        for (int face = 1; face <= 6; face++) {
            System.out.println("Face " + face + ": " + counts[face] + " times");
        }
    }
}
