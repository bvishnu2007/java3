class ATM {

    int accountNumber;
    private int pin;
    private double balance;
    ATM(int accountNumber, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = balance;
    }
    boolean verifyPin(int enteredPin) {
        if (pin == enteredPin) {
            return true;
        } else {
            return false;
        }
    }
    void withdraw(int enteredPin, double amount) {

        if (verifyPin(enteredPin)) {

            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount");
            } else if (amount > balance) {
                System.out.println("Insufficient balance");
            } else {
                balance = balance - amount;
                System.out.println("Withdrawal successful");
                System.out.println("Withdrawn amount: " + amount);
            }
        } else {
            System.out.println("Incorrect PIN");
        }
    }
    void balanceEnquiry(int enteredPin) {
        if (verifyPin(enteredPin)) {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Available Balance: " + balance);
        } else {
            System.out.println("Incorrect PIN");
        }
    }
    public static void main(String[] args) {
        ATM a1 = new ATM(101, 1234, 10000);
        a1.withdraw(1234, 2000);
        a1.balanceEnquiry(1234);
        a1.withdraw(1111, 1000);
        a1.withdraw(1234, 15000);
        a1.withdraw(1234, -500);
    }
}