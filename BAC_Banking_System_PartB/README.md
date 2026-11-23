# BAC Banking System – Part B (No Maven)

This is a plain Java project. **Maven is not used.**

## Technologies
- JDK 17 or newer
- JavaFX SDK (download and configure manually)
- MySQL Server 8+
- MySQL Connector/J JAR (JDBC driver)
- IntelliJ IDEA or VS Code

## 1. Install the required software
1. Install JDK 17 or newer.
2. Install MySQL Server and MySQL Workbench.
3. Download the JavaFX SDK matching your operating system and JDK from:
   https://gluonhq.com/products/javafx/
4. Download MySQL Connector/J from:
   https://dev.mysql.com/downloads/connector/j/
5. Extract the JavaFX SDK and Connector/J archive.

## 2. Configure the project libraries
Create a `lib` folder in the project root.
- Copy the MySQL Connector/J JAR into `lib/`.
- JavaFX is supplied separately as an SDK. Do not copy only the JavaFX source files; use the SDK's `lib` directory.

### IntelliJ IDEA
1. Open the project folder.
2. Choose **File → Project Structure → Project**.
3. Set the Project SDK to JDK 17 or newer.
4. Choose **Libraries → + → Java** and select the MySQL Connector/J JAR inside `lib`.
5. Add the JavaFX SDK `lib` directory as a library.
6. Under **Run → Edit Configurations**, create an Application configuration:
   - Main class: `bw.ac.bac.banking.view.BankingApplication`
   - VM options (replace the path with your JavaFX SDK location):
     `--module-path "C:\javafx-sdk-21\lib" --add-modules javafx.controls`
   - Working directory: project root.

### VS Code
Install the **Extension Pack for Java**.
1. Open the project folder.
2. Add the Connector/J JAR and JavaFX SDK library to the Java project referenced libraries.
3. Configure the JavaFX VM arguments in `.vscode/launch.json` using the example provided in `.vscode/launch.json.example`.
4. Ensure the JDK used by VS Code is JDK 17 or newer.

## 3. Create the database
1. Open MySQL Workbench and connect to your local MySQL server.
2. Run `database/schema.sql`.
3. Run `database/sample_data.sql`.

Set the database credentials using environment variables:
- `BANK_DB_URL` (default: `jdbc:mysql://localhost:3306/bac_banking?useSSL=false&serverTimezone=UTC`)
- `BANK_DB_USER` (default: `root`)
- `BANK_DB_PASSWORD` (your MySQL password)

If you prefer, edit the defaults in `src/main/java/bw/ac/bac/banking/util/Database.java`. Do not commit real passwords to GitHub.

## 4. Run the application
Run `bw.ac.bac.banking.view.BankingApplication` from your IDE with JavaFX VM options configured.

## 5. Run the unit tests
The test source is in `src/test/java`. To run it, add JUnit 5 to your IDE test libraries. JUnit is not required to run the main application. If your lecturer does not require automated unit tests, you can demonstrate the business rules through the manual integration test plan in `docs/PART_B_IMPLEMENTATION_REPORT.md`.

## Demo users
There are no pre-created login users. Register a customer in the application. To make an administrator after registering, run:
```sql
UPDATE users SET role='ADMIN' WHERE username='your_username';
```

## Business rules implemented
- Savings: deposits allowed; withdrawals rejected; monthly interest = balance × 0.0005 (0.05%).
- Investment: opening deposit must be at least BWP 500.00; deposits and withdrawals allowed; monthly interest = balance × 0.05 (5%).
- Cheque: only employed customers may open it; employer name and address required.
- Withdrawals cannot exceed the available balance.
- Monetary values use `BigDecimal`.
- Deposit, withdrawal, account opening and interest updates use database transactions.

## Important academic note
Test the application in your own environment and record actual results. Do not mark tests as passed until they have been run. Understand the classes and be ready to explain the implementation.
