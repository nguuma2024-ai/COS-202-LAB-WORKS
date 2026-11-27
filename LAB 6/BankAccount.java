//Matric Number: CIS/CSC/24/095
//Name:TERPINE NGUUMA KENNETH
//Dept:COMPUTER SCIENCE
//Task 6.4

//Bank Account
public class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance >= 0 ? initialBalance : 0;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.printf("Deposited: %.2f%n", amount);
        } else {
            System.out.println("Deposit failed: Amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal failed: Amount must be positive.");
        } else if (amount > balance) {
            System.out.printf("Withdrawal of %.2f failed: Insufficient funds (Overdraft prevented).%n", amount);
        } else {
            balance -= amount;
            System.out.printf("Withdrew: %.2f%n", amount);
        }
    }

    @Override
    public String toString() {
        return String.format("BankAccount[%s | Holder: %s | Balance: %.2f]", accountNumber, accountHolder, balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("9150751048", "Samuel Terfa", 5000.00);
        System.out.println("Initial: " + account);

        account.deposit(2500.00);
        System.out.println("After deposit: " + account);

        account.withdraw(3000.00);
        System.out.println("After withdrawal: " + account);

        // Attempt an overdraft
        account.withdraw(10000.00);
        System.out.println("After overdraft attempt: " + account);
    }
}

