import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private BigDecimal balance = BigDecimal.ZERO;
    private final List<String> history = new ArrayList<>();

    public BigDecimal getBalance() {
        return balance;
    }

    public List<String> getHistory() {
        return List.copyOf(history);
    }

    public boolean deposit(BigDecimal amount) {
        if (amount.signum() <= 0) {
            return false;
        }
        balance = balance.add(amount);
        history.add("Deposit: $" + amount.toPlainString());
        return true;
    }

    public boolean withdraw(BigDecimal amount) {
        if (amount.signum() <= 0 || amount.compareTo(balance) > 0) {
            return false;
        }
        balance = balance.subtract(amount);
        history.add("Withdrawal: $" + amount.toPlainString());
        return true;
    }
}
