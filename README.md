# Simple Bank (Java)

![Tests](https://github.com/omar-lk0/simple_bank_java/actions/workflows/tests.yml/badge.svg)

A console banking application written in Java. It manages a single account from a text menu.

## Features
- Show the current balance
- Deposit and withdraw money
- View the transaction history
- Unit tests with JUnit 5, run automatically by GitHub Actions
- Rejects invalid input, negative amounts and overdrafts
- Uses `BigDecimal` to avoid floating-point rounding errors with money

## Requirements
JDK 17 or newer (Maven is only needed for the tests)

## Run
```bash
git clone https://github.com/omar-lk0/simple_bank_java.git
cd simple_bank_java
javac -d out src/main/java/*.java
java -cp out Main
```

## Test
```bash
mvn test
```

## Project structure
- `src/main/java/Main.java`: menu and user input
- `src/main/java/BankAccount.java`: balance, rules and history
- `src/test/java/BankAccountTest.java`: unit tests

## Limitations
The balance is kept in memory, so it resets when the program closes.

## Possible improvements
- Save the balance to a file
- Support multiple accounts

## License
MIT, see [LICENSE](LICENSE).
