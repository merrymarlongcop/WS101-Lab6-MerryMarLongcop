import java.math.BigDecimal;

// Savings account that earns interest
public class SavingsAccount extends Account implements InterestBearing {

    public SavingsAccount(BigDecimal initialBalance) {
        super(initialBalance);
    }

    @Override
    public void deposit(BigDecimal amount)
            throws InvalidInputException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidInputException(
                    "Amount must be greater than zero."
            );
        }

        balance = balance.add(amount);

        System.out.println(
                "Deposit completed. Current Balance: " + balance
        );
    }

    @Override
    public void withdraw(BigDecimal amount)
            throws InvalidInputException,
                   InsufficientFundsException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidInputException(
                    "Amount must be greater than zero."
            );
        }

        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException(
                    "Not enough balance available."
            );
        }

        balance = balance.subtract(amount);

        System.out.println(
                "Withdrawal completed. Current Balance: " + balance
        );
    }

    @Override
    public void calculateInterest() {

        BigDecimal interest =
                balance.multiply(new BigDecimal("0.03"));

        balance = balance.add(interest);

        System.out.println(
                "Interest applied. Updated Balance: " + balance
        );
    }
}