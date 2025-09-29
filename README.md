# Bank Account Simulation

Simple bank account simulation using Java OOP. This project demonstrates accounts with deposit, withdraw and transaction history.

## Features

- Create account with ID, holder name and initial deposit
- View all accounts
- Deposit and Withdraw (with insufficient-funds check)
- Transaction history (timestamped)
- Delete account (only when balance is zero)

## Project Structure

BankAccountSimulation/
├─ Account.java
├─ Bank.java
├─ BankApp.java
├─ README.md
└─ .gitignore

## How to Run

1. Open terminal in project folder.
2. Compile:
javac *.java
3. Run:
java BankApp

## Example Run

===== Bank Account Simulation =====
1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 1
--- Create Account ---
Enter Account ID: 1
Enter Account Holder Name: Yasin
Enter initial deposit (0 for none): 500
Account created: ID: 1 | Name: Yasin | Balance: 500.00

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 2
--- All Accounts ---
ID: 1 | Name: Yasin | Balance: 500.00

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 3
--- Deposit ---
Enter Account ID: 1
Enter amount to deposit: 250
Deposit successful. New balance: 750.0

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 2
--- All Accounts ---
ID: 1 | Name: Yasin | Balance: 750.00

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 4
--- Withdraw ---
Enter Account ID: 1
Enter amount to withdraw: 250
Withdraw successful. New balance: 500.0

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 2
--- All Accounts ---
ID: 1 | Name: Yasin | Balance: 500.00

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 5
--- Transaction History ---
Enter Account ID: 1
2025-09-29T21:23:44.316239800 | Initial deposit | Amount: 500.00 | Balance: 500.00
2025-09-29T21:24:07.174126200 | Deposit | Amount: 250.00 | Balance: 750.00
2025-09-29T21:24:29.014162200 | Withdraw | Amount: 250.00 | Balance: 500.00

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 6
--- Delete Account ---
Enter Account ID to delete: 1
Cannot delete account with non-zero balance. Withdraw funds first.

1. Create Account
2. View Accounts
3. Deposit
4. Withdraw
5. View Transaction History
6. Delete Account
7. Exit
Enter your choice: 7
Exiting... Goodbye!