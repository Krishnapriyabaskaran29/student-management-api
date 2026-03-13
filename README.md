Student Management System (Full Stack)
A comprehensive Full Stack application designed to manage student records, course enrollments, and administrative tasks. This project features a robust Spring Boot REST API backend and an interactive Frontend for seamless data management.

🚀 Features
Student Management: Complete CRUD operations (Create, Read, Update, Delete) for student profiles.

Course Management: Admins can add, update, and remove courses.

Enrollment System: Students can register and enroll in various available courses.

Responsive UI: A clean and user-friendly interface for both Admins and Students.

Database Integration: Persistent storage using MySQL with Hibernate/JPA.

🛠️ Tech Stack
Backend: Java, Spring Boot, Spring Data JPA, Hibernate.

Frontend: HTML5, CSS3, JavaScript (ES6).

Database: MySQL (XAMPP).

Tools: VS Code, Postman (API Testing), Git/GitHub.

📋 Prerequisites
Before running the project, ensure you have the following installed:

Java Development Kit (JDK 17 or higher)

XAMPP Control Panel (for MySQL and Apache)

Maven (integrated in VS Code)

⚙️ Setup & Installation
1. Database Configuration
Open XAMPP Control Panel and start Apache and MySQL.

If your MySQL is running on port 3307, ensure the application.properties matches:

Properties
spring.datasource.url=jdbc:mysql://localhost:3307/student_mgmt_db?createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=
2. Backend Setup
Navigate to the student-mgmt-api folder.

Run the Spring Boot application using your IDE or command line:

Bash
mvn spring-boot:run
3. Frontend Setup
Navigate to the Frontend folder.

Open home.html or login.html in any modern web browser to interact with the system.

📡 API Endpoints (Quick Reference)
Method	Endpoint	Description
GET	/api/students	Fetch all students
POST	/api/students	Register a new student
GET	/api/courses	List all courses
POST	/api/enrollment/confirm	Confirm course enrollment

Author
Krishnapriya Baskaran 

