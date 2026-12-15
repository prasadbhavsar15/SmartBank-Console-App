# 🏦 SmartBank — Console Bank Management System

A console-based banking application developed using **Core Java, JDBC, and Oracle Database 26ai**. SmartBank provides separate Customer and Admin portals to manage customer registration, account operations, fund transfers, transaction history, and account status management.

The project demonstrates practical Java programming, database connectivity, SQL operations, and JDBC transaction management.

## 🚀 Key Features

### 👤 Customer Module

- **Customer Registration (KYC Information):** Collects customer details, including name, DOB, phone number, email, address, Aadhaar number, PAN number, and initial deposit.
- **Automatic ID Generation:** Generates unique Customer IDs (`CUSTxxx`) and Account Numbers (`SBIxxx`).
- **Customer Login:** Authenticates customers using their Customer ID and checks account status.
- **Deposit Money:** Adds money to the customer's account and records transaction details.
- **Withdraw Money:** Processes withdrawals while checking available balance.
- **Fund Transfer:** Supports peer-to-peer money transfers using JDBC transaction management.
- **Mini Statement:** Displays transaction history with transaction IDs, transaction types, amounts, target account numbers, and timestamps.
- **Account Information:** Displays customer details, account number, balance, debit amount, and account status.

### 🛡️ Admin Module

- **Admin Authentication:** Separate admin login portal using the `BMSADMINLOGIN` table.
- **View All Customers:** Displays registered customer information.
- **Search Customer:** Searches for individual customer records.
- **View All Accounts:** Displays customer account information.
- **Transaction Monitoring:** Views all transactions and searches specific transactions.
- **Freeze Account:** Restricts banking transactions for selected accounts.
- **Unfreeze Account:** Restores transaction access to frozen accounts.
- **Close Customer Account:** Provides account closure functionality.
- **Daily Transaction Summary:** Displays daily banking transaction details.

## 🛠️ Technology Stack

| Technology | Usage |
|---|---|
| Java 26 | Core Java, OOP, Collections, Exception Handling |
| JDBC | Database connectivity and SQL execution |
| Oracle Database 26ai | Relational database |
| SQL | Queries, constraints, sequences, and table management |
| PreparedStatement | Parameterized SQL queries |
| Git & GitHub | Version control and project hosting |
| Eclipse IDE | Development environment |

## 🗄️ Database Schema

SmartBank uses four main tables to organize customer information, account balances, transaction records, and administrator credentials.

### 1. Customer Registration Table

Stores customer registration and personal information.

```sql
CREATE TABLE BMSCUSTOMERREGISTRATION (
    CUSTOMER_ID     VARCHAR2(15) PRIMARY KEY,
    ACCOUNT_NO      VARCHAR2(15) UNIQUE NOT NULL,
    NAME            VARCHAR2(50) NOT NULL,
    DOB             DATE NOT NULL,
    PH_NO           VARCHAR2(15) UNIQUE NOT NULL,
    EMAIL           VARCHAR2(50) UNIQUE NOT NULL,
    ADDRESS         VARCHAR2(100),
    AADHAR_NO       VARCHAR2(12) UNIQUE NOT NULL,
    PAN_NO          VARCHAR2(10) UNIQUE NOT NULL,
    INITIAL_DEPO    NUMBER(12,2) DEFAULT 0,
    STATUS          VARCHAR2(15) DEFAULT 'unfreeze'
);
```

### 2. Customer Login & Account Table

Stores customer account information and balance details.

```sql
CREATE TABLE BMSCUSTOMERLOGIN (
    CUSTOMER_ID     VARCHAR2(15) PRIMARY KEY,
    ACCOUNT_NO      VARCHAR2(15) UNIQUE NOT NULL,
    NAME            VARCHAR2(50) NOT NULL,
    CREDIT          NUMBER(12,2) DEFAULT 0,
    DEBIT           NUMBER(12,2) DEFAULT 0,
    STATUS          VARCHAR2(15) DEFAULT 'unfreeze',
    CONSTRAINT FK_CUST_REG
    FOREIGN KEY (CUSTOMER_ID)
    REFERENCES BMSCUSTOMERREGISTRATION(CUSTOMER_ID)
);
```

### 3. Transaction History Table

Maintains a record of banking transactions.

```sql
CREATE TABLE BMSTXNHISTORY (
    TXN_ID          VARCHAR2(15) PRIMARY KEY,
    ACCOUNT_NO      VARCHAR2(15) NOT NULL,
    TXN_TYPE        VARCHAR2(15) NOT NULL,
    AMOUNT          NUMBER(12,2) NOT NULL,
    TARGET_ACC      VARCHAR2(15),
    TXN_DATE        DATE DEFAULT SYSDATE
);
```

### 4. Admin Login Table

Stores administrator login credentials.

```sql
CREATE TABLE BMSADMINLOGIN (
    USERNAME        VARCHAR2(20) PRIMARY KEY,
    PASSWORD        VARCHAR2(20) NOT NULL
);

INSERT INTO BMSADMINLOGIN (USERNAME, PASSWORD)
VALUES ('ADMIN', 'ADMIN');
```

### 5. Database Sequences

Used for generating unique customer, account, and transaction identifiers.

```sql
CREATE SEQUENCE CUSTOMER_ID
START WITH 173 INCREMENT BY 1;

CREATE SEQUENCE ACCOUNT_NO
START WITH 173 INCREMENT BY 1;

CREATE SEQUENCE TXN_ID
START WITH 100 INCREMENT BY 1;
```

**Note:** Adjust sequence starting values according to your existing database records. The example admin credentials are for development and demonstration purposes only.

## ⚙️ Setup & Execution

### Prerequisites

- JDK 26
- Oracle Database 26ai Free
- Eclipse IDE or another Java IDE
- Oracle JDBC Driver (`ojdbc` compatible with your JDK)
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/prasadbhavsar15/SmartBank-Console-App.git
```

### 2. Configure Oracle Database

- Start your Oracle Database service.
- Connect through SQL*Plus or Oracle SQL Developer.
- Execute the required table creation and sequence scripts.
- Insert the default administrator credentials.

### 3. Configure JDBC Connection

Update the database connection details in your database configuration class.

Example:

```java
String url = "jdbc:oracle:thin:@//localhost:1521/FREE";
String username = "YOUR_USERNAME";
String password = "YOUR_PASSWORD";
```

Use your actual Oracle service name and keep database credentials outside publicly shared source code.

### 4. Add Oracle JDBC Driver

Add the compatible Oracle JDBC JAR file to your project's build path.

### 5. Run the Application

Run the main Java class from Eclipse IDE and select the Customer or Admin portal from the console menu.

## 💡 Engineering Concepts Demonstrated

- Object-Oriented Programming (OOP)
- JDBC Database Connectivity
- PreparedStatement and ResultSet
- SQL Queries and Database Constraints
- Primary Keys and Foreign Keys
- Oracle Sequences
- Exception Handling
- JDBC Transaction Management
- ACID Transaction Concepts
- Commit, Rollback, and Savepoints
- Input Validation
- Console-Based Application Development

## 📂 Project Information

**Project Name:** SmartBank — Console Bank Management System

**Developer:** Prasad Bhavsar

**Category:** Java Backend / JDBC Project

**Database:** Oracle Database 26ai

**Repository:** [SmartBank-Console-App](https://github.com/prasadbhavsar15/SmartBank-Console-App)

**Developed with ☕ Java and dedication.**
