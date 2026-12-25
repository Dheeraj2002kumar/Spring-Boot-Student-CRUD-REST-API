# Spring Boot Student CRUD REST API

A simple Student Management REST API built using **Spring Boot**, **Spring MVC**, **JDBC (JdbcTemplate)**, and **PostgreSQL**. This project demonstrates how to build REST endpoints using a layered architecture and perform Create, Read, Update, and Delete (CRUD) operations without using JPA or Hibernate.

## Features

- Create a student
- Retrieve all students
- Retrieve a student by ID
- Update student details
- Delete a student
- PostgreSQL database integration using `JdbcTemplate`
- Layered MVC architecture: Controller, Service, Repository, and Model
- JSON request and response handling

## Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.1 | Application framework |
| Spring Web / Spring MVC | REST API and HTTP request handling |
| Spring JDBC | Database operations using `JdbcTemplate` |
| PostgreSQL | Relational database |
| Maven | Dependency and build management |
| Postman | API testing |
| IntelliJ IDEA | Development environment |

## Project Structure

```text
studentcrud/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentcrud/
│   │   │   ├── StudentcrudApplication.java
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   ├── model/
│   │   │   │   └── Student.java
│   │   │   ├── repository/
│   │   │   │   └── StudentRepository.java
│   │   │   └── service/
│   │   │       └── StudentService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── screenshots/
├── pom.xml
└── README.md
```

## Database Setup

### 1. Create the database

Open PostgreSQL using DBeaver or the `psql` terminal and run:

```sql
CREATE DATABASE spring_student_db;
```

Connect to the `spring_student_db` database before creating the table.

### 2. Create the students table

```sql
CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    course VARCHAR(100) NOT NULL
);
```

### 3. Configure the database connection

Update `src/main/resources/application.properties` with your local PostgreSQL credentials:

```properties
spring.application.name=StudentCRUD
server.port=8080

spring.datasource.url=jdbc:postgresql://localhost:5432/spring_student_db
spring.datasource.username=YOUR_POSTGRES_USERNAME
spring.datasource.password=YOUR_POSTGRES_PASSWORD
spring.datasource.driver-class-name=org.postgresql.Driver
```

Replace the username and password placeholders with your local PostgreSQL credentials. Do not commit real passwords to a public repository.

> **Note:** This project uses JDBC. The `students` table must exist before you call the API; JDBC does not automatically create it.

## Run the Application

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 21 and Maven are configured.
4. Create the PostgreSQL database and table using the SQL above.
5. Set your database credentials in `application.properties`.
6. Load or reload Maven dependencies.
7. Run `StudentcrudApplication.java`.

The application starts on:

```text
http://localhost:8080
```

## REST API Endpoints

Base URL: `http://localhost:8080/api/students`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/students` | Add a new student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get a student by ID |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

### 1. Create a student

**POST** `/api/students`

Request body:

```json
{
  "name": "Dheeraj Kumar",
  "email": "dheeraj@gmail.com",
  "course": "MCA"
}
```

Do not send the `id` field when creating a student; PostgreSQL generates it automatically.

### 2. Get all students

**GET** `/api/students`

Returns the list of students stored in the database.

### 3. Get a student by ID

**GET** `/api/students/1`

Returns the student whose ID is `1`, if it exists.

### 4. Update a student

**PUT** `/api/students/1`

Request body:

```json
{
  "name": "Dheeraj Kumar",
  "email": "dheeraj.updated@gmail.com",
  "course": "MCA - Software Development"
}
```

### 5. Delete a student

**DELETE** `/api/students/1`

Deletes the student with ID `1`.

## Test with Postman

1. Start the Spring Boot application.
2. Open Postman.
3. Select the required HTTP method.
4. Enter the endpoint URL.
5. For POST and PUT, select **Body → raw → JSON**.
6. Enter the JSON request body and click **Send**.
7. Check the response and verify the data in PostgreSQL.

## Screenshots

Add your actual project screenshots to the `screenshots/` folder. Use the filenames below, or update the image paths to match your filenames.

### 1. Application running

![Spring Boot application running](Imgs/img.png)

### 2. Create student API

![Create student API in Postman](Imgs/img_1.png)

### 3. Get all students API

![Get all students API in Postman](Imgs/img_2.png)

### 4. Update student API

![Update student API in Postman](Imgs/img_3.png)

### 5. Delete student API

![Delete student API in Postman](Imgs/img_4.png)

### 6. PostgreSQL students table

![Students table in PostgreSQL](Imgs/img_5.png)

## Architecture

The application follows a layered architecture:

```text
Client (Postman)
      |
      v
StudentController
      |
      v
StudentService
      |
      v
StudentRepository (JdbcTemplate)
      |
      v
PostgreSQL Database
```

- **Model:** Represents the Student data.
- **Controller:** Receives HTTP requests and returns HTTP responses.
- **Service:** Holds the application/business logic.
- **Repository:** Runs SQL queries using `JdbcTemplate`.
- **Database:** Stores student records in PostgreSQL.

## Learning Outcomes

- Understand Spring Boot application structure.
- Build REST APIs using Spring MVC annotations.
- Understand Controller, Service, Repository, and Model layers.
- Connect a Spring Boot application to PostgreSQL.
- Perform SQL CRUD operations using `JdbcTemplate`.
- Test REST endpoints using Postman.

## Future Improvements

- Add input validation.
- Add centralized exception handling.
- Add pagination and sorting.
- Add unit and integration tests.
- Move database credentials to environment variables.

## Author

**Dheeraj Kumar**

- GitHub: [Dheeraj2002kumar](https://github.com/Dheeraj2002kumar)
- LinkedIn: [linkedin.com/in/dheeraj73](https://www.linkedin.com/in/dheeraj73/)