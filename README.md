# Employee Management REST API

A RESTful API built using Java and Spring Boot to perform CRUD operations on employee records, with PostgreSQL for persistent data storage.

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
- Custom exception handling.
- Appropriate HTTP status codes.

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
3. Configure your database credentials in `application.properties` using `application.properties.example` as a template.

**Note:** The actual `application.properties` file is excluded from GitHub to protect credentials.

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
Client → Controller → Service → Repository
                              ↓
                     Spring Data JPA
                              ↓
                          Hibernate
                              ↓
                         PostgreSQL
```

## Future Improvements

- Input validation
- Entity relationships
- Pagination and sorting
- Unit and integration testing
- Spring Security

---

**Project:** Employee Management REST API  
**Purpose:** Backend development practice using Java and Spring Boot.