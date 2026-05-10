
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}


class BankAccount {
    private double balance;


    public BankAccount(double balance) {
        this.balance = balance;
    }


    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
          
            throw new InsufficientBalanceException("Insufficient balance! Available: " + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful! Remaining balance: " + balance);
        }
    }
}


public class BankSystem {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(5000);

        try {
 
            account.withdraw(6000); 
        } catch (InsufficientBalanceException e) {
       
            System.out.println("Error: " + e.getMessage());
        } finally {
           
            System.out.println("Transaction attempt completed");
        }
    }
}