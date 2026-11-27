// Matric number: CIS/CSC/24/095
// Name: TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
// Task 2.1

//Conversion of temperature to Fahrenheit
public class TemperatureConverter {
    public static void main(String[] args) {
        double celsius = 36.6;
        
        // Using 9.0/5.0 ensures precise decimal division
        double fahrenheit = celsius * (9.0 / 5.0) + 32;

        System.out.println("36.6 Celsius in Fahrenheit is: " + fahrenheit);
    }
}
