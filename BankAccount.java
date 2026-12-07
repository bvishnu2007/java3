class BankAccount {
    int accountNumber;
    String accountHolderName;
    double balance;
    BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }
    void withdraw(double amount) {
        if (amount <= balance && amount > 0) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount(101, "Vishnu", 10000);
        BankAccount b2 = new BankAccount(102, "Rahul", 5000);
        b1.deposit(2000);
        b1.withdraw(3000);
        b1.displayBalance();
        b2.deposit(1000);
        b2.withdraw(8000);
        b2.displayBalance();
    }
}