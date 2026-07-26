package Armstrong_Number;

class BankAccount {
    // Encapsulated field
    private double balance = 0.0;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Transaction Failed: Insufficient balance!");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            balance -= amount;
            System.out.println("Successfully withdrew: ₹" + amount);
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class MainBank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        
        account.deposit(5000);
        System.out.println("Current Balance: ₹" + account.getBalance());
        
        account.withdraw(2000);
        System.out.println("Current Balance: ₹" + account.getBalance());
        
        account.withdraw(4000); // Will trigger insufficient balance
    }
}

