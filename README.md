# Course Enrollment Management System

A Java web application for managing course enrollments using Hibernate ORM, Servlets, and JSPs.

## Features

- **Course Management**: Add, list, update, and delete courses with fields like courseId, courseName, credits, and capacity.
- **Enrollment Management**: Add, list, update, and delete enrollments with studentId, courseId, and enrollmentDate.
- **Capacity Validation**: Prevents enrollments when course capacity is reached.
- **Database Synchronization**: Hibernate automatically manages database operations.

## Technologies Used

- Java 11
- Hibernate 5.6
- MySQL 8.0
- Servlet API 4.0
- JSP 2.3
- JSTL 1.2
- Maven

## Project Structure

```
CourseEnrollmentSystem/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── university/
│       │           └── enrollment/
│       │               ├── config/
│       │               │   └── HibernateUtil.java
│       │               ├── entity/
│       │               │   ├── Course.java
│       │               │   └── Enrollment.java
│       │               ├── dao/
│       │               │   ├── CourseDAO.java
│       │               │   └── EnrollmentDAO.java
│       │               ├── service/
│       │               │   ├── CourseService.java
│       │               │   └── EnrollmentService.java
│       │               └── controller/
│       │                   ├── CourseServlet.java
│       │                   └── EnrollmentServlet.java
│       ├── resources/
│       │   ├── hibernate.cfg.xml
│       │   └── log4j.properties (optional)
│       └── webapp/
│           ├── WEB-INF/
│           │   ├── web.xml
│           │   └── lib/ (JARs if not using Maven)
│           ├── jsp/
│           │   ├── course/
│           │   │   ├── addCourse.jsp
│           │   │   ├── listCourses.jsp
│           │   │   ├── updateCourse.jsp
│           │   │   └── deleteCourse.jsp
│           │   └── enrollment/
│           │       ├── addEnrollment.jsp
│           │       ├── listEnrollments.jsp
│           │       ├── updateEnrollment.jsp
│           │       └── deleteEnrollment.jsp
│           └── index.jsp
├── pom.xml
└── README.md
```

## Setup Instructions

1. **Clone or Download the Project**:
   - Place the project in your workspace.

2. **Database Setup**:
   - Install MySQL and create a database named `course_enrollment_db`.
   - Update `hibernate.cfg.xml` with your MySQL credentials if different.

3. **Build the Project**:
   - Ensure Maven is installed.
   - Run `mvn clean install` in the project root.

4. **Deploy to Server**:
   - Deploy the generated WAR file to a servlet container like Apache Tomcat 9+.
   - Start the server.

5. **Access the Application**:
   - Open a browser and go to `http://localhost:8080/CourseEnrollmentSystem/` (adjust port if needed).

## Usage

- Navigate to the home page.
- Manage courses via the "Manage Courses" link.
- Manage enrollments via the "Manage Enrollments" link.
- Use the provided forms to add, edit, or delete records.
- Capacity validation will prevent over-enrollment.

## Entities and Relationships

- **Course**: Has many Enrollments (@OneToMany).
- **Enrollment**: Belongs to a Course (@ManyToOne).

## Annotations Used

- @Entity, @Table, @Id, @GeneratedValue, @Column, @OneToMany, @ManyToOne, @JoinColumn, @Temporal.

## Notes

- Ensure MySQL is running before starting the application.
- Hibernate will create/update tables automatically based on `hibernate.hbm2ddl.auto=update`.
- For production, change database credentials and consider security measures.
