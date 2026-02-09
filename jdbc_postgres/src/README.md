JDBC PostgreSQL Standalone Application

Student Information
Name: Dia Hajjar
Email: dia.hajjar@net.usj.edu.lb

Project Overview:
This project demonstrates the use of JDBC (Java Database Connectivity) to access a PostgreSQL 16 database from a standalone Java application.
The implementation is based on the JDBC example presented in class, and has been adapted to work with PostgreSQL.
The goal of this assignment is to show a clear understanding of:
JDBC driver loading
Database connection establishment
SQL query execution
Result processing using ResultSet
Proper resource management

Technologies Used:
Java (Standalone application)
JDBC API
PostgreSQL 16
PostgreSQL JDBC Driver (version 42.7.4)
Maven (dependency management)
IntelliJ IDEA

Database Setup:
The PostgreSQL database is hosted locally.
Database Details:
Database name: jdbc_demo
Table name: students

Table Structure:
| Column | Type    | Description   |
| ------ | ------- | ------------- |
| id     | SERIAL  | Primary key   |
| name   | VARCHAR | Student name  |
| email  | VARCHAR | Student email |


Project Implementation:
The Java application performs the following steps:
Loads the PostgreSQL JDBC driver using Class.forName
Establishes a connection to the PostgreSQL database using DriverManager
Creates a SQL statement
Executes a SELECT query on the students table
Reads and displays the retrieved data from the ResultSet
Closes all JDBC resources properly

This approach strictly follows the structure of the JDBC example seen in class, without introducing additional frameworks or abstractions.

How to Run the Project:
Prerequisites
Java (JDK 11 or higher)
PostgreSQL 16 running locally
Maven installed (or Maven support in IntelliJ)

Steps:
Start PostgreSQL and ensure the database jdbc_demo exists
Verify that the students table contains at least one record
Open the project in IntelliJ IDEA
Run the TestJDBC class
Observe the output printed in the console

Sample Output:
YOUR FULL NAME - your.email@example.com
Process finished with exit code 0

This output confirms that:
The JDBC connection was successful
The SQL query was executed correctly
Data was retrieved from PostgreSQL and displayed by the Java application

Screenshots:
This repository includes screenshots demonstrating:
PostgreSQL database and table creation
Data insertion and query execution in pgAdmin
IntelliJ project structure
Source code (TestJDBC.java)
Program execution and console output
These screenshots serve as proof of correct implementation and successful execution.

Repository Structure:
jdbc_postgres
├─ src
│  └─ main
│     └─ java
│        └─ TestJDBC.java
├─ screenshots
├─ pom.xml
└─ README.md

Notes:
This project intentionally uses basic JDBC features only, exactly as introduced in class
No ORM frameworks  were used
The focus is on clarity, correctness, and adherence to the course material

Conclusion:
This assignment successfully demonstrates how a standalone Java application can interact with a PostgreSQL database using JDBC, following the methodology taught during lectures.