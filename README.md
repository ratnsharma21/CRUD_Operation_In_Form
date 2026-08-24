# Student Attendance System

A simple **Java GUI-based Student Attendance Management System** using **Java Swing, JDBC, and MySQL**.

## Functionality

* Add a new student
* View all student records
* Update student attendance
* Delete a student record
* Display data using a GUI table
* Connect Java application with MySQL using JDBC
* Show success/error messages using GUI popups

## Project Structure

```text
StudentAttendance/
│
├── src/
│   └── StudentJDBC.java
│
├── .gitignore
│
└── db.properties
```

> `db.properties` contains my database credentials and i excluded it from GitHub.

## Technologies Used

* Java
* Java Swing
* JDBC
* MySQL
* Git & GitHub

## Database

The application uses a `student` table with:

```text
rtu_roll_no
name
attendance
```

## Application Flow

```text
GUI
 ↓
User Input
 ↓
JDBC
 ↓
MySQL Database
 ↓
Result
 ↓
JTable / Message Dialog
```

## CRUD Operations

| Operation | Function          |
| --------- | ----------------- |
| Create    | Add Student       |
| Read      | View All Data     |
| Update    | Update Attendance |
| Delete    | Delete Student    |

## Run

1. Configure the MySQL connection in `db.properties`.
2. Compile and run `StudentJDBC.java`.
3. Use the GUI buttons to manage student attendance.
