# Employee Management REST API

A backend project built using Java and Spring Boot to manage employee records. It supports CRUD operations, department management, JWT authentication and PostgreSQL database integration.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Spring Security
- JWT
- Maven
- JUnit 5 and Mockito

## Features

- Create, view, update and delete employees.
- Assign employees to departments.
- Store employee and user details in PostgreSQL.
- Validate incoming requests.
- Handle exceptions and return proper HTTP status codes.
- Use DTOs to transfer data.
- Manage database transactions.
- Secure endpoints using Spring Security and JWT.
- Support ADMIN and USER roles.
- Use BCrypt for password encryption.
- Configure development and production profiles.
- Monitor application health using Spring Boot Actuator.
- Write automated tests for different application layers.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/employees` | Add an employee |
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| PUT | `/employees/{id}` | Update an employee |
| DELETE | `/employees/{id}` | Delete an employee |
| GET | `/company` | Get company name |
| GET | `/app-info` | Get application information |
| GET | `/actuator/health` | Check application health |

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
├── security/
└── EmployeeManagementApplication.java
```

## Database Setup

1. Install PostgreSQL.
2. Create a database named `employee_management`.
3. Configure the database credentials in `application.properties`.
4. Add a department before creating an employee.

```sql
INSERT INTO departments (name)
VALUES ('Engineering');
```

## Authentication

The application uses JWT authentication.

- Users can log in to receive a JWT.
- Passwords are stored using BCrypt encryption.
- Different roles are supported, including ADMIN and USER.
- Protected endpoints require a valid JWT in the Authorization header.

```text
Authorization: Bearer <token>
```

## Testing

Automated tests are written using JUnit 5, Mockito and MockMvc.

The project includes:
- Repository tests
- Service layer tests
- Controller tests
- Integration tests

Currently, all 21 tests are passing.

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

Run tests:

```bash
mvn test
```

The application runs at `http://localhost:8080`.

---

This project was built while learning Java and Spring Boot, with a focus on REST API development, database operations, security and testing.