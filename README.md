# Courses Tracker Application

A Spring Boot web application for managing online courses with role-based security and 
CRUD operations.

## Overview

This application provides a comprehensive course management system with secure 
user authentication and authorization. Users can view courses, while administrators 
have full CRUD capabilities including adding, updating, and deleting courses. The 
system features role-based security with separate USER and ADMIN roles, database 
integration with H2, and a responsive web interface built with Thymeleaf templates.

## Features

- **Role-Based Security**: Separate USER and ADMIN roles with different access levels
- **CRUD Operations**: Complete Create, Read, Update, Delete functionality for courses
- **User Authentication**: Secure login system with encrypted passwords
- **Course Management**: Track course details including title, category, instructor, 
- price, duration
- **Category System**: Organized course categories (Technology, Business, Health & 
- Fitness)
- **Responsive UI**: Clean, styled interface with CSS styling
- **Database Integration**: H2 in-memory database with predefined schema and data
- **Access Control**: Protected admin routes with permission-denied handling

## Technologies Used

- Java
- Spring Boot
- Spring Security
- Spring Data JDBC
- Thymeleaf (Template Engine)
- H2 Database
- Lombok
- HTML5/CSS3
- Maven

## Project Structure

```
├── src/main/java/com/coursestracker/
│   ├── CoursesTrackerApplication.java    # Main Spring Boot application
│   ├── beans/
│   │   ├── Course.java                   # Course entity model
│   │   ├── CourseCategory.java           # Course category model
│   │   └── User.java                     # User entity model
│   ├── controllers/
│   │   └── CourseController.java         # Web controller for course operations
│   ├── database/
│   │   └── DatabaseAccess.java           # Data access layer with JDBC operations
│   └── security/
│       ├── SecurityConfig.java           # Spring Security configuration
│       └── UserDetailsServiceImp.java    # Custom user details service
├── src/main/resources/
│   ├── data.sql                          # Initial data setup
│   ├── schema.sql                        # Database schema definition
│   ├── static/css/
│   │   ├── index-css.css                 # Styling for main courses page
│   │   ├── insert-update-delete-css.css  # Styling for CRUD forms
│   │   └── permission-denied-css.css     # Styling for error page
│   └── templates/                        # Thymeleaf templates
│       ├── secure/
│       │   ├── index.html                # Main courses listing page
│       │   ├── insert.html               # Course creation form
│       │   ├── update.html               # Course update form
│       │   └── admin/delete.html         # Course deletion form (admin only)
│       └── error/permission-denied.html  # Access denied page
├── .gitignore                           # Git ignore rules
└── README.md                            # Project documentation
```

## How It Works

1. **Authentication**: Users log in with email/password credentials
2. **Authorization**: Spring Security enforces role-based access control
3. **Course Viewing**: All authenticated users can view the course catalog
4. **Course Management**: Admins can create, update, and delete courses
5. **Data Persistence**: All operations persist to H2 database via JDBC
6. **Security Enforcement**: Protected routes redirect unauthorized users
7. **Form Handling**: Thymeleaf processes form submissions and displays data

## Usage

1. **Prerequisites**: Java 17+, Maven
2. **Clone Repository**: `git clone <repository-url>`
3. **Navigate to Project**: `cd courses-tracker`
4. **Run Application**: `mvn spring-boot:run`
5. **Access Application**: Open `http://localhost:8080`
6. **Login Credentials**:
    - Admin: `veronica` / `admin`
    - User: `user1` / `user`
7. **Access H2 Console**: `http://localhost:8080/h2-console`

## Sample Data

The application comes with preloaded sample data:

```
Courses:
- Java Programming (Technology) - John Doe - $99.99
- Digital Marketing Basics (Business) - Jane Smith - $79.99  
- Yoga for Beginners (Health & Fitness) - Arjun Patel - $59.99

Users:
- veronica (ADMIN role)
- user1 (USER role)
```

## Key Programming Concepts Demonstrated

- **Spring Boot Architecture**: Auto-configuration and embedded server
- **Dependency Injection**: Autowired components and service layers
- **Spring Security**: Authentication, authorization, and password encryption
- **Model-View-Controller**: Separation of concerns with controllers and templates
- **Data Access Layer**: Repository pattern with named parameter JDBC
- **Template Engine**: Server-side rendering with Thymeleaf
- **Exception Handling**: Custom error pages and security exceptions
- **Bean Validation**: Form validation and data binding
- **Role-Based Access Control**: Method-level and URL-based security

## Future Enhancements

- Add user registration functionality
- Create REST API endpoints

## Author

Veronica Pankova  
Date: July 2025