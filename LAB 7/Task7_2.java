//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 7.2

//Temperature methods. 
public class Task7_2 {

    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static void main(String[] args) {
        System.out.printf("%-12s | %-12s%n", "Celsius", "Fahrenheit");
        System.out.println("---------------------------");

        for (int c = 0; c <= 100; c += 10) {
            double f = celsiusToFahrenheit(c);
            System.out.printf("%-12d | %-12.1f%n", c, f);
        }
    }
}
