# Online Student Management System Using Spring and Hibernate

## Objective
This mini-project demonstrates the integration of **Spring Framework** and **Hibernate ORM** for managing student records. It includes:
- Dependency Injection using Spring (Java-based configuration)
- CRUD operations using Hibernate
- Transaction Management for fee payment and refund operations

## Features
- Add, update, delete, and view students
- Manage fee payments and refunds with transaction safety
- Spring-managed service layer integrating with Hibernate DAO

## Technologies Used
- Java 17+
- Spring Framework (Core, ORM, Context)
- Hibernate ORM 6+
- MySQL Database
- Maven build

## Setup Instructions
1. Import this project into an IDE (Eclipse/IntelliJ) as a Maven project.
2. Configure MySQL and update credentials in `hibernate.cfg.xml`.
3. Run `MainApp.java` to interact with the system.

## Table Structure (MySQL)
```sql
CREATE TABLE students (
  id INT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(50),
  course VARCHAR(50),
  fees DOUBLE
);
```
