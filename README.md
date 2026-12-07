# HireHub – Job Portal Management System

## About the Project
HireHub is a Java-based Job Portal Management System that connects candidates and recruiters. Candidates can explore job opportunities and apply for jobs, while recruiters can manage job postings and applications.

## Technologies Used
- Java (Core Java, OOP)
- JDBC
- MySQL
- Eclipse IDE

## Features

### Candidate
- User Registration and Login
- View All Jobs
- Search Jobs by Title
- View Job Details
- Apply for Jobs
- View My Applications

### Recruiter
- Recruiter Login
- Add New Jobs
- View All Jobs
- Update Job Details
- Delete Own Job Postings
- View All Applications
- Update Application Status

### Additional Features
- Role-Based Access Control
- Database Connectivity using JDBC
- PreparedStatement for SQL operations
- Foreign Key Constraints
- Application Status Validation
- Job Ownership Validation

## Database
Database Name: `jobconnect_db`

Tables:
- `users`
- `jobs`
- `applications`

## Project Structure

```text
com.jobconnect
│
├── Main.java
├── DBConnection.java
├── User.java
├── Job.java
├── Application.java
├── UserDAO.java
├── JobDAO.java
└── ApplicationDAO.java
```

## How to Run the Project

1. Install Java JDK.
2. Install Eclipse IDE.
3. Install MySQL and MySQL Workbench.
4. Create the `jobconnect_db` database.
5. Configure the MySQL JDBC Connector.
6. Open the project in Eclipse.
7. Run `Main.java`.

## Project Purpose
This project was developed to practise Java programming, JDBC, MySQL database integration, CRUD operations, and role-based access control.

## Author
Neha Agale