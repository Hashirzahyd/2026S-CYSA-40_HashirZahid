class BankAccount {
    private double balance;

    BankAccount(double initial) {
        balance = initial;
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }
        balance = balance + amount;
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdraw amount");
        } else if (amount > balance) {
            System.out.println("Rejected: insufficient balance");
        } else {
            balance = balance - amount;
        }
    }

    double getBalance() {
        return balance;
    }
}

public class Task13 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000);
        acc.deposit(500);
        System.out.println("After deposit 500: " + acc.getBalance());
        acc.withdraw(300);
        System.out.println("After withdraw 300: " + acc.getBalance());
        acc.withdraw(5000);
        System.out.println("After withdraw 5000: " + acc.getBalance());
        acc.deposit(200);
        System.out.println("After deposit 200: " + acc.getBalance());
        acc.withdraw(1400);
        System.out.println("After withdraw 1400: " + acc.getBalance());
    }
}
