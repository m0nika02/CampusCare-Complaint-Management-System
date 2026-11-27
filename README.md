# CampusCare – College Complaint & Grievance Management System

CampusCare is a web-based complaint management system developed using Java and Spring Boot. It provides students with a centralized platform to submit complaints, track their status, and view remarks from administrators. It also enables administrators to manage complaints efficiently through a separate dashboard.

## Features

### Student Module
- Student registration and login.
- Secure password hashing using BCrypt.
- Submit complaints with title, category, description, and priority.
- View complaint history and track complaint status.
- View remarks added by administrators.

### Admin Module
- Separate administrator login.
- View and manage student complaints.
- Update complaint status: Pending, In Progress, and Resolved.
- Add, edit, and delete complaint remarks.
- Dashboard statistics for monitoring complaints.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Application development framework |
| Spring MVC | Handles web requests and application flow |
| JdbcTemplate | Database operations |
| Thymeleaf | Dynamic HTML pages |
| HTML & CSS | Frontend design |
| MySQL | Database management |
| Maven | Project build and dependency management |

## Database Structure

The project uses a MySQL database named `campuscare_db` with four tables:

- `students` – Stores student information.
- `admins` – Stores administrator login details.
- `complaints` – Stores complaints submitted by students.
- `complaint_remarks` – Stores remarks added by administrators.

## Prerequisites

- Java JDK (compatible with the project configuration)
- Maven
- MySQL Server
- Visual Studio Code or another Java IDE

## Setup and Installation

1. Clone the repository:

   ```bash
   git clone YOUR_GITHUB_REPOSITORY_URL
   ```

2. Open the project folder containing `pom.xml`.

3. Create a MySQL database:

   ```sql
   CREATE DATABASE campuscare_db;
   ```

4. Configure your database credentials using environment variables:

   ```text
   DB_USERNAME=root
   DB_PASSWORD=your_mysql_password
   ```

5. Run the application:

   ```bash
   mvn spring-boot:run
   ```

6. Open the application in your browser:

   `http://localhost:8080`

## Complaint Status Workflow

- **Pending:** Complaint has been submitted and is awaiting action.
- **In Progress:** Administrator is working on the complaint.
- **Resolved:** Complaint has been addressed.

## Author

Developed as an MCA academic project.


## Application Screenshots

### 1. Home Page
![CampusCare Home Page](screenshots/home.png)

### 2. Student Registration
![Student Registration](screenshots/studentregistration.png)

### 3. Student Login
![Student Login](screenshots/studentlogin.png)

### 4. Student Dashboard
![Student Dashboard](screenshots/studentdash.png)

### 5. Submit Complaint
![Complaint Form](screenshots/complaintform.png)

### 6. My Complaints
![My Complaints](screenshots/mycomplaints.png)

### 7. Admin Login
![Admin Login](screenshots/adminlogin.png)

### 8. Admin Dashboard
![Admin Dashboard](screenshots/admindash.png)
