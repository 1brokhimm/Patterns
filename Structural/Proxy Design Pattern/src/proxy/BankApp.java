package proxy;

public class BankApp {

    public static void main(String[] args) {
        
        RealBankAccount realAccount =
                new RealBankAccount(1000);

        System.out.println("=== USER LOGGED IN ===");

        BankAccount loggedInProxy =
                new BankAccountProxy(realAccount, true);

        loggedInProxy.withdraw(200);

        System.out.println("\n=== USER NOT LOGGED IN ===");

        BankAccount loggedOutProxy =
                new BankAccountProxy(realAccount, false);

        loggedOutProxy.withdraw(300);
    }
}