class InsufficientFundsException extends Exception {
    InsufficientFundsException(String message) {
        super(message);
    }
}

class Account {
    double balance;

    Account(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Short by " + (amount - balance));
        }
        balance = balance - amount;
    }
}

public class Task41 {
    static String finallyDemo() {
        try {
            System.out.println("In try: about to return");
            return "value returned from try";
        } finally {
            System.out.println("In finally: runs BEFORE the method really returns");
        }
    }

    public static void main(String[] args) {
        Account acc = new Account(500);
        try {
            acc.withdraw(200);
            System.out.println("Balance: " + acc.balance);
            acc.withdraw(400);
            System.out.println("This line is skipped");
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction finished");
        }
        System.out.println(finallyDemo());
    }
}
