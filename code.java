class BankAccount {

    // Encapsulated variables
    private String accountHolderName;
    private int accountNumber;
    private double balance;

    // Constructor
    public BankAccount(String name, int accNo, double initialBalance) {
        this.accountHolderName = name;
        this.accountNumber = accNo;
        this.balance = initialBalance;
    }

    // Getter methods
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    // Display details
    public void displayAccountDetails() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}

public class code{
    public static void main(String[] args) {

        BankAccount acc1 = new BankAccount("NagaThilak", 123456, 10000);

        acc1.displayAccountDetails();

        acc1.deposit(5000);
        acc1.withdraw(3000);

        System.out.println("Updated Balance: " + acc1.getBalance());
    }
}