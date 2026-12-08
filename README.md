# Employee Management REST API

A REST API built using Java and Spring Boot to manage employee records, with PostgreSQL for data storage.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Postman

## Features

- Create, retrieve, update and delete employees.
- Automatic ID generation.
- PostgreSQL database integration.
- Layered architecture.
- DTO-based data transfer.
- Employee and Department relationship.
- Input validation.
- Custom exception handling.
- Proper HTTP status codes.
- Transaction management.

## Project Structure

```text
src/main/java/com/example/employeemanagement/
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
| POST | `/employees` | Create employee |
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |

## Database Configuration

1. Install PostgreSQL.
2. Create a database named `employee_management`.
3. Configure your database credentials in `application.properties` using `application.properties.example` as a reference.

**Note:** The actual `application.properties` file is excluded from GitHub to protect database credentials.

## Run Locally

Clone the repository:

```bash
git clone https://github.com/ThandavaKrishna999/spring-boot-crud-api.git
cd employee-management
```

Run the application on Windows:

```bash
mvnw.cmd spring-boot:run
```

The application runs at `http://localhost:8080`.

## Architecture

```text
Client → Controller → Service → Repository → Database
```

---

**Project:** Employee Management REST API  
**Purpose:** Practising backend development with Java and Spring Boot.