
class BankAccount {
    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int acc, double bal) {
        accountNumber = acc;
        balance = bal;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest(balance));
    }

    static double calculateInterest(double amount) {
        return amount * interestRate / 100;
    }

    static void changeRate(double rate) {
        interestRate = rate;
    }
}

class Bank {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, 10000);
        BankAccount a2 = new BankAccount(1002, 20000);

        System.out.println("Initial Interest Rate: " + BankAccount.interestRate);

        a1.display();
        a2.display();

        BankAccount.changeRate(8.0);

        System.out.println("\nUpdated Interest Rate: " + BankAccount.interestRate);

        a1.display();
        a2.display();
    }
}
