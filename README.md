# Mini Banking System (Java OOP)

A console-based Banking Management System built in Java to demonstrate core **Object-Oriented Programming (OOP)** principles, exception handling, and Java Collections.

## Features
- **Create Accounts:** Open new **Saving Accounts** (with a minimum balance rule of Rs. 1000) or **Current Accounts** (with custom overdraft limits).
- **Deposit Money:** Securely deposit funds with input validation.
- **Withdraw Money:** Account-specific withdrawal rules enforced at runtime.
- **Account Inquiry:** View individual account details or list all registered accounts.

## OOP Concepts Applied
- **Abstraction:** `Account` is an abstract base class defining common attributes and an abstract `withdraw()` contract.
- **Encapsulation:** Sensitive fields (`accountNumber`, `holderName`, `balance`) are protected using `private`/`protected` access modifiers and accessed via getters and controlled methods.
- **Inheritance:** `SavingAccount` and `CurrentAccount` extend the `Account` superclass to reuse core functionality.
- **Polymorphism:** Method overriding (`@Override`) allows `withdraw()` to behave differently for Saving vs. Current accounts, managed uniformly via an `ArrayList<Account>`.
- **Custom Exception Handling:** Uses `InsufficientFundsException` to gracefully handle invalid withdrawals without crashing the application.

## Project Structure

```
Bank System/
    |__ src/
    |     |__ Account.java
    |     |__ SavingAccount.java
    |     |__ CurrentAccount.java
    |     |__ BankSystem.java
    |__ .gitignore
    |__ README.md