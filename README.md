# Employee Management REST API

A simple REST API built with Java and Spring Boot to manage employee records. It uses PostgreSQL to store employee data.

## Technologies

- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Spring Boot Actuator
- Postman

## Prerequisites

- Java JDK
- Maven
- PostgreSQL

## Features

- Create, view, update and delete employees.
- Store employee data in PostgreSQL.
- Automatic ID generation.
- Associate employees with departments.
- Use DTOs to transfer data.
- Validate incoming requests.
- Handle errors using custom exceptions.
- Return appropriate HTTP status codes.
- Manage database operations using transactions.
- Manage application configuration using `@Value` and `@ConfigurationProperties`.
- Support different environments using Spring Profiles.
- Configure application logging.
- Monitor application health using Spring Boot Actuator.

## Project Structure

```text
src/main/java/com/example/employeemanagement/
├── config/
│   └── AppProperties.java
├── controller/
├── service/
├── repository/
├── entity/
│   ├── Employee.java
│   └── Department.java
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
| GET | `/company` | Get the company name |
| GET | `/app-info` | Get application information |
| GET | `/actuator/health` | Check application health |

**Note:** A department must already exist in the database before creating an employee. Use its ID as `departmentId` in the request.

## Example

Create an employee using:

`POST /employees`

Request body:

```json
{
    "name": "Ravi",
    "departmentId": 1
}
```

Response: `201 Created`

```json
{
    "id": 1,
    "name": "Ravi",
    "departmentId": 1
}
```

### Error Response

If an employee with the requested ID doesn't exist:

`GET /employees/999`

Response: `404 Not Found`

```json
{
    "timestamp": "2026-12-09T10:00:00",
    "status": 404,
    "error": "Not Found",
    "message": "Employee not found: 999",
    "path": "/employees/999",
    "validationErrors": null
}
```

## Configuration and Profiles

Application settings are maintained in `application.properties`.

Related configuration values are grouped using `@ConfigurationProperties` in `AppProperties`.

The project also supports different Spring Profiles:

- `application-dev.properties`
- `application-prod.properties`

To run the application using the development profile:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

## Logging and Monitoring

Application logging levels are configured in `application.properties`.

The project uses SLF4J for application logging.

Spring Boot Actuator is used to monitor application health.

Health endpoint:

`GET /actuator/health`

## Database Setup

1. Install PostgreSQL.
2. Create a database named `employee_management`.
3. Configure the database URL, username and password in `application.properties`.
4. Use `application.properties.example` as a reference.

The actual `application.properties` file is excluded from GitHub to avoid exposing database credentials.

Make sure a department record exists before creating an employee. You can create one using:

```sql
INSERT INTO departments (name)
VALUES ('Engineering');
```

Use the generated department ID as `departmentId` when creating an employee.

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

The application will start at `http://localhost:8080`.

## Application Flow

```text
Client → Controller → Service → Repository → PostgreSQL
```

---

Built as a learning project to practise Java, Spring Boot, REST APIs and database integration.