# Student Course Management System

A Java-based web application for managing student registrations, course enrollments, and course assignments. Built with Spring Boot, Spring MVC, Hibernate, MySQL, and Thymeleaf using a layered MVC architecture.

## Features

- Student registration and login
- Session-based authentication and logout
- Course browsing and course information
- Course enrollment and unenrollment
- Personalized enrolled-course dashboard
- Course-specific assignment viewing
- Duplicate email and course enrollment prevention
- Database persistence using Hibernate ORM

## Tech Stack

- **Backend:** Java 17, Spring Boot 3.3.5, Spring MVC
- **Frontend:** Thymeleaf, HTML, CSS
- **Database:** MySQL
- **ORM:** Hibernate
- **Build Tool:** Maven
- **Architecture:** MVC, Service Layer, DAO Pattern

## System Architecture

```text
Thymeleaf Views
      |
  Controllers
      |
 Service Layer
      |
   DAO Layer
      |
  Hibernate
      |
    MySQL
```

The application separates web request handling, business logic, and data persistence into dedicated layers to improve maintainability and organization.

## Database Design

The system uses four primary entities:

| Entity | Description |
|---|---|
| Student | Stores student account information |
| Course | Stores course information and credits |
| Enrollment | Associates students with enrolled courses |
| Assignment | Stores course assignments and due dates |

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17
- MySQL Server
- Git

### 1. Clone the repository

```bash
git clone https://github.com/kazukismt/student-course-management-system.git
cd student-course-management-system
```

### 2. Create the database

Run the following command in your MySQL client:

```sql
CREATE DATABASE IF NOT EXISTS studentcms;
```

Hibernate is configured to create or update the database tables when the application starts.

### 3. Configure database credentials

In Windows PowerShell, set the following environment variables:

```powershell
$env:DB_USERNAME = "your_mysql_username"
$env:DB_PASSWORD = "your_mysql_password"
```

An optional `DB_URL` environment variable can be used to specify a different MySQL connection URL.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux:

```bash
bash mvnw spring-boot:run
```

### 5. Open the application

Visit `http://localhost:8080` in your browser.

Course and assignment data must be added separately to demonstrate course browsing and enrollment.

## Available Routes

| Method | Route | Description |
|---|---|---|
| GET | `/` | Home page |
| GET/POST | `/register` | Student registration |
| GET/POST | `/login` | Student login |
| GET | `/logout` | Student logout |
| GET | `/courses` | Browse courses |
| POST | `/enroll/{courseId}` | Enroll in a course |
| GET | `/my-courses` | View enrolled courses |
| POST | `/unenroll/{enrollmentId}` | Unenroll from a course |
| GET | `/courses/{courseId}/assignments` | View course assignments |

## Future Improvements

- Integrate Spring Security and BCrypt password hashing
- Strengthen authorization checks for enrollment operations
- Add automated unit and integration tests
- Add administrative course and assignment management

## Author

**Rui Tao**

Developed as a CSYE 6220 academic project at Northeastern University.

This application is intended for educational and local demonstration purposes.