// Matric number: CIS/CSC/24/095
// Name: TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
// Task 2.4 

// A program to Convert 10,000 seconds into hours, minutes and seconds using / and %.
public class TimeConverter {
    public static void main(String[] args) {
        int totalSeconds = 10000;

        // 1 hour = 3600 seconds (60 minutes * 60 seconds)
        int hours = totalSeconds / 3600; 
        
        // Find the remaining seconds after extracting hours, then divide by 60 for minutes
        int minutes = (totalSeconds % 3600) / 60; 
        
        // The leftover seconds that don't make a full minute
        int seconds = totalSeconds % 60; 

        // Print results
        System.out.println("Total Seconds: " + totalSeconds);
        System.out.println("Result: " + hours + " hours, " + minutes + " minutes, and " + seconds + " seconds");
    }
}
