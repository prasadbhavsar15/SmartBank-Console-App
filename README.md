SmartBank — Console Bank Management System

A console-based banking application built using Core Java (Java 26), JDBC, and Oracle Database 26ai. SmartBank supports both Customer and Admin portals, implementing KYC customer onboarding, account freeze/unfreeze controls, transaction audit logs, and ACID-compliant peer-to-peer fund transfers.

Key Features


Customer Module

• Customer Registration (KYC): Onboards new customers with DOB, phone number, email, address, Aadhaar, PAN, and initial deposit, automatically generating Customer IDs (CUSTxxx) and Account Numbers (SBIxxx).
• Secure Customer Login: Authenticates active (unfreeze) customer accounts using PreparedStatement to prevent SQL injection.
• Deposits & Withdrawals: Processes real-time balance credits and debits while validating against insufficient funds and logging every transaction.
• ACID-Compliant Fund Transfers: Executes atomic peer-to-peer transfers using manual JDBC transaction control (setAutoCommit(false), commit(), and rollback()), preventing partial updates and safely managing row-level locks.
• Transaction History / Mini-Statement: Displays timestamped audit trails (Deposite, Withdraw, Transfer) with unique transaction IDs (TXNxxx) and target account details.

Admin Module

• Admin Authentication: Dedicated admin portal (BMSADMINLOGIN) for bank staff operations.
• Account Status Management: Enables administrators to freeze or unfreeze customer accounts to restrict unauthorized transactions.
• Customer & Ledger Oversight: Allows administrators to inspect registered customer KYC records and monitor system-wide transaction history.

Tech Stack

• Language: Java 26 (Core Java, Collections, Exception Handling)
• Database Connectivity: JDBC (PreparedStatement, Connection, ResultSet, Savepoint/Transaction Control)
• Database: Oracle Database 26ai (SQL*Plus / Oracle Sequences)
• Version Control: Git & GitHub

Database Schema (Oracle Database 26ai)

Run the following SQL scripts in your Oracle 26ai environment to create the required tables and sequences:
sql
-- 1. Customer Registration & KYC Table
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
    INITIAL_DEPOSIT NUMBER(12, 2) DEFAULT 0,
    STATUS          VARCHAR2(15) DEFAULT 'unfreeze'
);

-- 2. Customer Login & Balance Ledger Table
CREATE TABLE BMSCUSTOMERLOGIN (
    CUSTOMER_ID     VARCHAR2(15) PRIMARY KEY,
    ACCOUNT_NO      VARCHAR2(15) UNIQUE NOT NULL,
    NAME            VARCHAR2(50) NOT NULL,
    CREDIT          NUMBER(12, 2) DEFAULT 0,
    DEBIT           NUMBER(12, 2) DEFAULT 0,
    STATUS          VARCHAR2(15) DEFAULT 'unfreeze',
    CONSTRAINT fk_cust_reg FOREIGN KEY (CUSTOMER_ID) REFERENCES BMSCUSTOMERREGISTRATION(CUSTOMER_ID)
);

-- 3. Transaction History Audit Table
CREATE TABLE BMSTXNHISTORY (
    TXN_ID          VARCHAR2(15) PRIMARY KEY,
    ACCOUNT_NO      VARCHAR2(15) NOT NULL,
    TXN_TYPE        VARCHAR2(15) NOT NULL,
    AMOUNT          NUMBER(12, 2) NOT NULL,
    TARGET_ACC      VARCHAR2(15),
    TXN_DATE        DATE DEFAULT SYSDATE
);

-- 4. Admin Login Table
CREATE TABLE BMSADMINLOGIN (
    USERNAME        VARCHAR2(20) PRIMARY KEY,
    PASSWORD        VARCHAR2(20) NOT NULL
);

-- Default Admin & Sequences
INSERT INTO BMSADMINLOGIN (USERNAME, PASSWORD) VALUES ('ADMIN', 'ADMIN');
CREATE SEQUENCE TXN_ID START WITH 100 INCREMENT BY 1;
Use code with caution.

Setup & Execution

1. Clone the repository:bash
git clone https://github.com/prasadbhavsar15/SmartBank-Console-App.git
Use code with caution.
2. Initialize Oracle 26ai Database:
	• Connect via SQL*Plus or SQL Developer and execute the schema script above.
3. Configure JDBC Connection:
	• Update your Oracle 26ai JDBC connection string (jdbc:oracle:thin:@//localhost:1521/FREEPDB1), username, and password in your database configuration class.
4. Add Oracle JDBC Driver & Run:
	• Ensure the Oracle 26ai JDBC driver (ojdbc17.jar or compatible) is added to your classpath, then compile and run the main application class using JDK 26.

Engineering Concepts Demonstrated

• ACID Transaction Integrity: Manual commit/rollback handling across multi-table balance updates and transaction history inserts.
• Role-Based Console Workflows: Separation of Customer banking features and Admin account governance (freeze/unfreeze).
• Relational Schema Design: Normalized 4-table design separating KYC registration data, active balance ledgers, audit logs, and admin credentials.
