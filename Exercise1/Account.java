import java.math.BigDecimal;

// Abstract class that serves as the base for all account types
public abstract class Account {

    protected BigDecimal balance;

    public Account(BigDecimal initialBalance) {
        this.balance = initialBalance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public abstract void deposit(BigDecimal amount)
            throws InvalidInputException;

    public abstract void withdraw(BigDecimal amount)
            throws InvalidInputException,
                   InsufficientFundsException;
}