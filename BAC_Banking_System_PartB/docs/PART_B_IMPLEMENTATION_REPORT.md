# Part B – System Implementation Report

## 1. Introduction
Part B implements the Banking System modelled in Part A. The application uses Java for the object-oriented model and business services, JavaFX for the graphical user interface, JDBC for persistence, and MySQL as the database management system.

## 2. Core model
`Customer` stores customer details and employment information. `Account` is an abstract superclass containing common account attributes and balance operations. `SavingsAccount`, `InvestmentAccount`, and `ChequeAccount` inherit from `Account`. `InterestBearing` is an interface implemented by interest-paying account types. This demonstrates abstraction, inheritance, encapsulation, interface use and polymorphism through overridden methods.

## 3. Business rules
- Savings accounts accept deposits but reject withdrawals. Interest is 0.05% monthly.
- Investment accounts require at least BWP 500.00 at opening, permit deposits and withdrawals, and earn 5% monthly interest.
- Cheque accounts can only be opened by employed customers and require employer name and address.
- Withdrawals greater than the available balance are rejected.
- Amounts are represented using `BigDecimal`, not floating-point types.

## 4. GUI and controllers
The JavaFX application provides login, customer registration, account listing, account opening, deposit, withdrawal and transaction history screens/actions. Controllers receive UI requests and call service classes. Views do not directly execute SQL or modify domain balances.

## 5. Database and JDBC
The MySQL schema contains `customers`, `users`, `accounts`, and `transactions`. Foreign keys link accounts to customers and transactions to accounts. DAO classes use prepared statements. Deposit, withdrawal, account opening and monthly interest operations use JDBC transactions with commit/rollback.

## 6. Security and reliability
Passwords are hashed using PBKDF2WithHmacSHA256 with a random salt. SQL statements are parameterized. The application checks user input and rejects invalid operations. The GUI session expires after 15 minutes of inactivity. Financial changes and their transaction records are committed together.

## 7. Integration testing plan and record
Run these tests in the configured MySQL environment and record the actual result and date before submission.

| Test | Steps | Expected result | Actual result |
|---|---|---|---|
| IT01 Registration | Register a new customer with valid details | Customer and hashed login record saved | To be completed |
| IT02 Login | Log in with correct credentials | Dashboard opens | To be completed |
| IT03 Invalid login | Enter incorrect password | Access denied with clear message | To be completed |
| IT04 Savings opening | Open Savings account with valid customer | Account is linked to customer | To be completed |
| IT05 Investment minimum | Attempt opening with BWP 499.99 | Rejected | To be completed |
| IT06 Investment valid | Open Investment with BWP 500.00 | Account created with opening transaction | To be completed |
| IT07 Cheque eligibility | Unemployed customer attempts Cheque account | Rejected | To be completed |
| IT08 Deposit | Deposit into an account | Balance and transaction history updated | To be completed |
| IT09 Savings withdrawal | Attempt withdrawal from Savings | Rejected; balance unchanged | To be completed |
| IT10 Overdraft | Withdraw more than available balance | Rejected; balance unchanged | To be completed |
| IT11 Transaction history | View account history | Correct transaction entries displayed | To be completed |
| IT12 Interest | Process monthly interest | Savings and Investment balances updated at correct rates | To be completed |
| IT13 Persistence | Close and reopen application | Saved data remains available | To be completed |
| IT14 Rollback | Cause a transaction failure during testing | No partial balance/transaction update | To be completed |

**Do not fill in “Pass” until each test has actually been run.** Capture screenshots and update the actual-result column with evidence from your environment.

## 8. Running the project
Follow the setup instructions in the project README. Run the unit tests using `mvn test`, then run the application using `mvn javafx:run`.

## 9. Limitations and next improvements
This is an academic prototype. Monthly interest is initiated by an administrator rather than automatically scheduled; a production system would use a controlled month-end job and prevent duplicate interest runs for the same month. Add role-specific administrator screens, account ownership checks on every operation, audit logging, and automated database integration tests before production use.
