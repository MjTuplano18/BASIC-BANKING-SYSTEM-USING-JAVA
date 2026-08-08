# Basic Banking System using Java

This is a simple, command-line banking application built with Java. It provides essential banking functionalities, allowing users to manage their accounts, perform transactions, and view their transaction history. The application ensures data persistence by saving account and transaction data to a file.

## Features

*   **Account Creation:** Create new bank accounts with unique account numbers and names.
*   **Deposit:** Add funds to an existing account.
*   **Withdraw:** Withdraw funds from an existing account, with checks for sufficient balance.
*   **Balance Inquiry:** Check the current balance of an account.
*   **Transaction History:** View a detailed list of all transactions for a specific account.
*   **Fund Transfer:** Transfer funds between accounts.
*   **Data Persistence:** All account and transaction data are saved to a file, ensuring that information is not lost when the application is closed.

## Getting Started

These instructions will get you a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

*   Java Development Kit (JDK) 21 or higher
*   Apache Maven

### Installing

1.  **Clone the repository:**

    ```bash
    git clone https://github.com/MjTuplano18/BASIC-BANKING-SYSTEM-USING-JAVA.git
    ```

2.  **Navigate to the project directory:**

    ```bash
    cd BASIC-BANKING-SYSTEM-USING-JAVA
    ```

3.  **Compile the project:**

    ```bash
    mvn compile
    ```

## Running the application

To run the application, execute the following command in the project's root directory:

```bash
mvn exec:java -Dexec.mainClass="Main"
```

## Running the tests

The project includes a suite of unit tests to ensure the reliability of the code. To run these tests, use the following command:

```bash
mvn test
```

## Built With

*   [**Java 21**](https://www.oracle.com/java/technologies/javase-jdk21-downloads.html) - The core programming language used for the application.
*   [**Apache Maven**](https://maven.apache.org/) - A powerful build automation and dependency management tool.
*   [**JUnit 5**](https://junit.org/junit5/) - The testing framework used for writing and running unit tests.

## Author

*   **MjTuplano18** - [GitHub Profile](https://github.com/MjTuplano18)