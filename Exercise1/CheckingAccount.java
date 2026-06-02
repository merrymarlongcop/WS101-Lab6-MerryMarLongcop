import java.math.BigDecimal;

// Checking account for regular transactions
public class CheckingAccount extends Account {

    public CheckingAccount(BigDecimal initialBalance) {
        super(initialBalance);
    }

    @Override
    public void deposit(BigDecimal amount)
            throws InvalidInputException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidInputException(
                    "Invalid deposit amount."
            );
        }

        balance = balance.add(amount);

        System.out.println(
                "Funds added successfully. Balance: " + balance
        );
    }

    @Override
    public void withdraw(BigDecimal amount)
            throws InvalidInputException,
                   InsufficientFundsException {

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidInputException(
                    "Invalid withdrawal amount."
            );
        }

        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException(
                    "Balance is insufficient for this transaction."
            );
        }

        balance = balance.subtract(amount);

        System.out.println(
                "Funds withdrawn successfully. Balance: " + balance
        );
    }
}