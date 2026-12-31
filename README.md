# Bank Management System (Java)

A console-based Bank Management System built in Java demonstrating Object-Oriented Programming (inheritance, encapsulation, and separation of concerns) with role-based menus for customers and administrators.

## Features

### Customer Portal

* **Account Registration (Sign Up):** Register with name, age, username, password, and an optional initial deposit.
* **Authentication (Sign In):** Log in using username and password.
* **Balance Inquiry:** View current account balance.
* **Deposits & Withdrawals:** Deposit funds or withdraw with insufficient-funds checking.
* **Transaction History:** View a log of the initial deposit, deposits, and withdrawals.

### Admin Panel

* **Admin Authentication:** Securely enter the admin menu via credentials check.
* **View Registered Users:** List all customer usernames, names, ages, and current balances.
* **Search User:** Look up a customer record by username.
* **Remove User:** Delete a customer account by username and record the action.
* **View Activity Logs:** Inspect system-level activity logs (`User Created`, `User Removed`).

## Project Structure

```text
src/
├── User.java             # Base class for credentials and authentication
├── Customer.java         # Customer model, balance management, and transaction logs
├── Admin.java            # Admin model, user management, and activity logging
├── ActivityLog.java      # Model representing an admin-visible activity entry
├── CustomerHandler.java  # CLI menus and input flow for customers
├── AdminHandler.java     # CLI menus and input flow for administrators
└── Main.java             # Program entry point
```

## Prerequisites

* **JDK 9 or higher** (compiled classes in local development targeted Java 22)
* Any terminal or Java IDE (IntelliJ IDEA, Eclipse, VS Code)

## How to Run

1. **Clone the repository:**

   ```bash
   git clone https://github.com/ShariarZaman-2004/Bank-Management-System-Java.git
   cd java-bank-management-system
   ```

2. **Compile the source files:**

   ```bash
   javac -d out src/*.java
   ```

3. **Run the application:**

   ```bash
   java -cp out <main>
   ```


## Limitations & Planned Improvements

* Data is stored in memory using `ArrayList` and resets when the application closes (future: file I/O or JDBC/MySQL persistence).
* Balances currently use `double` (future: migrate to `BigDecimal` for exact currency math).
* Passwords are stored in plain text (future: password hashing).
* Add input validation for negative/zero amounts, duplicate usernames, and non-numeric input.
* Route customer deposits and withdrawals into the admin `ActivityLog`.
