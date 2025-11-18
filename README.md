# Employee-Management-CoreJava

This repository contains a Core Java Employee Management System (console application) created for resume/projects.

## About
A simple CRUD console application that uses JDBC to connect to MySQL. It supports:
- Add Employee
- List Employees
- Update Employee
- Delete Employee

## How to run (quick)
1. Update DB details in `src/com/example/employee/Config.java`
2. Create database:
   mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS employee_db;"
3. Compile:
   javac -d out src/com/example/employee/*.java src/com/example/employee/*/*.java
4. Run:
   java -cp out:libs/mysql-connector-java-8.0.33.jar com.example.employee.App

(Windows: use `;` instead of `:` in classpath)

## Notes
- Make sure `libs/mysql-connector-java-8.0.33.jar` is present or adjust the path to your JDBC driver.
- The app auto-creates the `employees` table on first run if it does not exist.
