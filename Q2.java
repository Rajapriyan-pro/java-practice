
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int accountNumber, String holderName,
                double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    // Copy constructor
    BankAccount(BankAccount obj) {
        this.accountNumber = obj.accountNumber;
        this.holderName = obj.holderName;
        this.balance = obj.balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(BankAccount obj, double rate, double min) {
        super(obj);
        interestRate = rate;
        minimumBalance = min;
    }

    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal Successful: " + amount);
        } else {
            System.out.println("Withdrawal Rejected!");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance += interest;
        System.out.println("Interest Credited: " + interest);
    }

    void display() {
        super.display();
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class Q2 {
    public static void main(String[] args) {

        BankAccount account =
            new BankAccount(1001, "Rahul", 10000);

        SavingsAccount savings =
            new SavingsAccount(account, 5, 3000);

        System.out.println("Savings Account Details");
        savings.display();

        System.out.println("\nWithdrawal Tests");

        savings.withdraw(4000);
        savings.withdraw(5000);

        System.out.println("\nAfter Interest");
        savings.creditInterest();
        savings.display();
    }
}
