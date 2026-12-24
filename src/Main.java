import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BankAccount account = new BankAccount();

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            switch (readLine("Enter your choice (1-5): ")) {
                case "1" -> showBalance();
                case "2" -> deposit();
                case "3" -> withdraw();
                case "4" -> showHistory();
                case "5" -> isRunning = false;
                default -> System.out.println("Invalid choice.");
            }
        }

        System.out.println("Thank you! Have a nice day!");
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("-----------------------");
        System.out.println("Banking System by Omar");
        System.out.println("1. Show balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transaction history");
        System.out.println("5. Exit");
        System.out.println("-----------------------");
    }

    private static void showBalance() {
        System.out.println("Your balance: $" + account.getBalance().setScale(2));
    }

    private static void showHistory() {
        if (account.getHistory().isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            account.getHistory().forEach(System.out::println);
        }
    }

    private static void deposit() {
        BigDecimal amount = readAmount("Enter an amount to deposit: ");
        if (amount == null) {
            return;
        }
        if (account.deposit(amount)) {
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Amount must be greater than zero.");
        }
    }

    private static void withdraw() {
        BigDecimal amount = readAmount("Enter an amount to withdraw: ");
        if (amount == null) {
            return;
        }
        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Amount must be greater than zero and not more than your balance.");
        }
    }

    // Returns null if the input is not a valid amount of money
    private static BigDecimal readAmount(String prompt) {
        try {
            BigDecimal amount = new BigDecimal(readLine(prompt));
            if (amount.scale() >= 0 && amount.scale() <= 2) {
                return amount;
            }
        } catch (NumberFormatException e) {
            // handled by the message below
        }
        System.out.println("Please enter a number with at most 2 decimals, e.g. 25.50");
        return null;
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        // "5" exits cleanly if the input stream ends
        return scanner.hasNextLine() ? scanner.nextLine().trim() : "5";
    }
}
