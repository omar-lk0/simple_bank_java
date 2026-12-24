# Simple Bank (Java)


A console banking application written in Java. It manages a single account from a text menu. needs JDK 17+

## Features
- Show the current balance
- Deposit and withdraw money
- View the transaction history
- Unit tests with JUnit 5, run automatically by GitHub Actions
- Rejects invalid input, negative amounts and overdrafts
- Uses `BigDecimal` to avoid floating-point rounding errors with money

## Run
```bash
javac -d out src/main/java/*.java
java -cp out Main
```


## Project structure
- `src/main/java/Main.java`: menu and user input
- `src/main/java/BankAccount.java`: balance, rules and history

## Limitations
The balance is kept in memory, so it resets when the program closes.

## Possible improvements
- Save the balance to a file
- Support multiple accounts

## License
MIT, see [LICENSE](LICENSE).
