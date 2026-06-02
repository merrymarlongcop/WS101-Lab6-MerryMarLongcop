import java.math.BigDecimal;

// Main class for testing the bank account system
public class Exercise1 {

    public static void main(String[] args) {

        try {

            System.out.println("=== Savings Account ===");

            SavingsAccount savings =
                    new SavingsAccount(
                            new BigDecimal("2000")
                    );

            savings.deposit(
                    new BigDecimal("700")
            );

            savings.withdraw(
                    new BigDecimal("400")
            );

            savings.calculateInterest();

            System.out.println();

            System.out.println("=== Checking Account ===");

            CheckingAccount checking =
                    new CheckingAccount(
                            new BigDecimal("1000")
                    );

            checking.withdraw(
                    new BigDecimal("250")
            );

            checking.withdraw(
                    new BigDecimal("1500")
            );

        } catch (InvalidInputException e) {

            System.out.println(
                    "Input Error: " + e.getMessage()
            );

        } catch (InsufficientFundsException e) {

            System.out.println(
                    "Transaction Failed: " + e.getMessage()
            );
        }
    }
}