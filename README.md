# Employee Management REST API

A REST API built with Java and Spring Boot to manage employee records. It uses PostgreSQL for data storage and Spring Security for authentication.

## Technologies

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Security
- Maven
- Spring Boot Actuator
- Postman

## Features

- Create, view, update and delete employees.
- Store employee data in PostgreSQL.
- Associate employees with departments.
- Use DTOs to transfer data.
- Validate incoming requests.
- Handle errors using custom exceptions.
- Return appropriate HTTP status codes.
- Manage database operations using transactions.
- Configure application settings using `@Value` and `@ConfigurationProperties`.
- Support different environments using Spring Profiles.
- Application logging and health monitoring.
- Authenticate users using Spring Security.
- Store user credentials in PostgreSQL.
- Encrypt passwords using BCrypt.
- Store user roles such as ADMIN and USER.
- Protect API endpoints using HTTP Basic Authentication.

## Project Structure

```text
src/main/java/com/example/employeemanagement/
├── config/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── exception/
└── EmployeeManagementApplication.java
```

## API Endpoints

Base URL: `http://localhost:8080`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/employees` | Create an employee |
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get an employee by ID |
| PUT | `/employees/{id}` | Update an employee |
| DELETE | `/employees/{id}` | Delete an employee |
| GET | `/company` | Get company name |
| GET | `/app-info` | Get application information |
| GET | `/actuator/health` | Check application health |

## Security

The application uses Spring Security with HTTP Basic Authentication.

- Users are stored in the PostgreSQL database.
- Passwords are encrypted using BCrypt.
- User roles are stored in the database.
- API requests require valid authentication credentials.

Authentication is handled using the HTTP `Authorization` header.

Common HTTP responses:

- `200 OK` – Request successful.
- `401 Unauthorized` – Authentication required or invalid credentials.
- `403 Forbidden` – Authenticated user does not have sufficient permissions.

## Database Setup

1. Install PostgreSQL.
2. Create a database named `employee_management`.
3. Configure the database URL, username and password in `application.properties`.
4. Use `application.properties.example` as a reference.

Make sure a department record exists before creating an employee.

```sql
INSERT INTO departments (name)
VALUES ('Engineering');
```

## Configuration and Profiles

Application settings are maintained in `application.properties`.

Related configuration values are grouped using `@ConfigurationProperties`.

The project supports different Spring Profiles:

- `application-dev.properties`
- `application-prod.properties`

## Logging and Monitoring

The application uses SLF4J for logging.

Spring Boot Actuator provides application health information.

Health endpoint:

`GET /actuator/health`

## Running the Project

Clone the repository:

```bash
git clone https://github.com/ThandavaKrishna999/spring-boot-crud-api.git
cd spring-boot-crud-api
```

Run the application:

```bash
mvn spring-boot:run
```

The application starts at:

`http://localhost:8080`

## Application Flow

```text
Client
  ↓
Spring Security
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
PostgreSQL
```

---

Built as a learning project to practise Java, Spring Boot, REST APIs, database integration and application security.