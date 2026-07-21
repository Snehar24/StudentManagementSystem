# Student Management System

## Introduction

The Student Management System is a web-based application developed using Java Servlets, JDBC, MySQL, HTML, CSS and Apache Tomcat. 
The application provides an efficient way to maintain student information through a simple and user-friendly interface. It enables an administrator to perform various operations such as adding, viewing, searching, updating and deleting student records stored in a MySQL database.

The project follows the Model-View-Controller (MVC) architecture, where Servlets act as controllers, HTML pages provide the user interface, the Student class represents the model and JDBC is used for database connectivity.

---

## Objectives

The main objective of this project is to provide a centralized system for managing student information electronically. It eliminates the need for maintaining records manually and allows administrators to perform database operations efficiently and accurately.

---

## Technologies Used

- Java 21
- Jakarta Servlet API
- JDBC
- MySQL
- Apache Tomcat 11
- Eclipse IDE for Enterprise Java Developers
- HTML5
- CSS3

---

## Features

The Student Management System provides the following functionalities:

- Administrator login with predefined credentials.
- Addition of new student records.
- Display of all student records.
- Searching for a student using the student ID.
- Updating existing student information.
- Deleting student records from the database.
- Session management for secure login and logout.
- Database connectivity using JDBC.

---

## Project Structure

```
StudentManagementSystem
│
├── src
│   └── main
│       ├── java
│       │   ├── controller
│       │   │   ├── LoginServlet.java
│       │   │   ├── LogoutServlet.java
│       │   │   ├── AddStudentServlet.java
│       │   │   ├── ViewStudentServlet.java
│       │   │   ├── UpdateStudentServlet.java
│       │   │   ├── DeleteStudentServlet.java
│       │   │   └── SearchStudentServlet.java
│       │   │
│       │   ├── dao
│       │   │   ├── DBConnection.java
│       │   │   └── StudentDAO.java
│       │   │
│       │   └── model
│       │       └── Student.java
│       │
│       └── webapp
│           ├── login.html
│           ├── dashboard.html
│           ├── addStudent.html
│           ├── searchStudent.html
│           ├── css
│           │   └── style.css
│           └── WEB-INF
│               └── web.xml
```

---

## Module Description

### Login Module

The Login Module authenticates the administrator before granting access to the application. Only valid credentials allow access to the dashboard. Invalid credentials display an appropriate error message.

Default Login Credentials:

```
Username : admin
Password : admin123
```

### Dashboard Module

The Dashboard serves as the main page after successful login. It provides navigation to all available operations including adding, viewing, searching and logging out.

### Add Student Module

The Add Student Module allows the administrator to insert new student details into the database. The following information is collected:

- Student ID
- Student Name
- Department
- Email Address
- Phone Number

### View Student Module

The View Student Module retrieves all student records from the database and displays them in tabular format. Each record includes options to update or delete the corresponding student.

### Search Student Module

The Search Student Module enables the administrator to search for a student using the Student ID. If the record exists, the student details are displayed.

### Update Student Module

The Update Student Module allows modification of existing student information. Updated values are stored immediately in the database.

### Delete Student Module

The Delete Student Module permanently removes a selected student record from the database after confirmation.

### Logout Module

The Logout Module invalidates the current user session and redirects the administrator back to the login page.

---

## Database Design

### Database

```sql
CREATE DATABASE stmsdb;
USE stmsdb;
```

### Admin Table

```sql
CREATE TABLE admin(
    username VARCHAR(30) PRIMARY KEY,
    password VARCHAR(30)
);
```

Insert the default administrator account:

```sql
INSERT INTO admin VALUES('admin','admin123');
```

### Student Table

```sql
CREATE TABLE student(
    student_id INT PRIMARY KEY,
    student_name VARCHAR(50),
    department VARCHAR(50),
    email VARCHAR(50),
    phone VARCHAR(15)
);
```

---

## Database Configuration

Modify the database connection details in the `DBConnection.java` file according to your local MySQL installation.

```java
private static final String URL = "jdbc:mysql://localhost:3306/stmsdb";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

---

## Software Requirements

The following software is required to execute this project successfully.

- Windows 10 or Windows 11
- Java Development Kit (JDK 21)
- Eclipse IDE for Enterprise Java Developers
- Apache Tomcat 11
- MySQL Server
- MySQL Workbench

---

## Installation and Execution

1. Clone or download the project from GitHub.
2. Import the project into Eclipse IDE.
3. Configure Apache Tomcat 11 as the application server.
4. Create the MySQL database named `stmsdb`.
5. Execute the SQL scripts to create the required tables.
6. Insert the default administrator credentials into the `admin` table.
7. Update the database username and password in `DBConnection.java`.
8. Add the MySQL Connector/J library to the project.
9. Run the project using Apache Tomcat.
10. Open the following URL in a web browser:

```
http://localhost:8080/StudentManagementSystem/login.html
```

---

## Application Workflow

```
Administrator Login
        |
        V
     Dashboard
        |
        +---- Add Student
        |
        +---- View Students
        |         |
        |         +---- Update Student
        |         |
        |         +---- Delete Student
        |
        +---- Search Student
        |
        +---- Logout
```

---

## Advantages

The application provides a centralized system for maintaining student records. It reduces manual work, improves data accuracy, provides faster access to information and simplifies student record management. The use of JDBC ensures reliable communication between the application and the MySQL database.

---

## Future Enhancements

This project can be extended by implementing additional features such as password encryption, role-based authentication, attendance management, course management, student photo upload, report generation in PDF or Excel format, pagination and email notifications.

---

## Author

Sneha Ramesh

---

## License

This project was developed for educational purposes as part of academic coursework.
