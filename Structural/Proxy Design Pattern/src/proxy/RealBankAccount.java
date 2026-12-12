package proxy;

public class RealBankAccount implements BankAccount {

    private double balance;

    public RealBankAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid amount!");
            return;
        }

        if (amount <= balance) {
            balance -= amount;

            System.out.println(
                    "Successfully withdrawn: $" + amount
            );

            System.out.println(
                    "Remaining balance: $" + balance
            );

        } else {
            System.out.println("Insufficient funds!");
        }
    }
}