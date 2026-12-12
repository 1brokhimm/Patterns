package proxy;

public class BankAccountProxy implements BankAccount {

    private RealBankAccount realAccount;
    private boolean isLoggedIn;

    public BankAccountProxy(
            RealBankAccount realAccount,
            boolean isLoggedIn
    ) {
        this.realAccount = realAccount;
        this.isLoggedIn = isLoggedIn;
    }

    @Override
    public void withdraw(double amount) {

        System.out.println("Withdrawal request: $" + amount);

        if (isLoggedIn) {

            System.out.println("Authorization successful!");

            realAccount.withdraw(amount);

        } else {

            System.out.println("Access denied! Please login first.");
        }

        System.out.println("-----------------------------");
    }
}