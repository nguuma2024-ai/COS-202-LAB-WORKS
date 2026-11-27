// Matric number: CIS/CSC/24/095
// Name: TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
// Task 2.3 

// A program Compute net salary and print it to two decimal places using String.format("%.2f", value).
public class SalaryCalculator {
    public static void main(String[] args) {
        // Inputs
        double grossSalary = 50000.00;
        final double TAX_RATE = 0.15; // 15% tax rate constant
        double deduction = 1200.50;   // Other flat deductions

        // Math: Net Salary = Gross - (Gross * Tax Rate) - Deduction
        double taxAmount = grossSalary * TAX_RATE;
        double netSalary = grossSalary - taxAmount - deduction;

        // Print formatted result
        System.out.println("Gross Salary: $" + String.format("%.2f", grossSalary));
        System.out.println("Tax Amount (15%): $" + String.format("%.2f", taxAmount));
        System.out.println("Other Deductions: $" + String.format("%.2f", deduction));
        System.out.println("Net Salary: $" + String.format("%.2f", netSalary));
    }
}
