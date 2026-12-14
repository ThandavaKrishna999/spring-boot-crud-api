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
- Lombok
- MapStruct
- Swagger / OpenAPI
- Maven
- JUnit 5 and Mockito
- Docker and Docker Compose

## Features

- Create, view, update and delete employees.
- Assign employees to departments.
- Store employee and user details in PostgreSQL.
- Validate requests and handle exceptions.
- Use DTOs to transfer data.
- Secure endpoints using Spring Security and JWT.
- Support ADMIN and USER roles.
- Configure development and production profiles.
- Monitor application health using Spring Boot Actuator.
- Document APIs using Swagger/OpenAPI.
- Write automated tests.
- Run the application and PostgreSQL using Docker Compose.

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

## API Documentation

Swagger UI:

`http://localhost:8080/swagger-ui/index.html`

JWT authentication is supported through the Swagger Authorize button.

## Database Setup

1. Install PostgreSQL.
2. Create a database named `employee_management`.
3. Configure database credentials in `application.properties`.
4. Configure the JWT secret.
5. Add a department before creating an employee.

## Authentication

The application uses JWT authentication. Passwords are stored using BCrypt, and protected endpoints require a valid JWT.

## Testing

Automated tests are written using JUnit 5, Mockito and MockMvc.

The test configuration uses an H2 in-memory database.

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

## Running with Docker

Create a `.env` file in the project root with the following configuration:

```env
POSTGRES_DB=employee_management
POSTGRES_USER=postgres
POSTGRES_PASSWORD=your_password
JWT_SECRET=your_jwt_secret
```

Start the application and PostgreSQL containers:

```bash
docker compose up --build -d
```

Check running containers:

```bash
docker compose ps
```

View application logs:

```bash
docker compose logs app
```

Stop the containers:

```bash
docker compose down
```

PostgreSQL data is stored in a Docker volume, so it remains available when the containers are restarted or recreated.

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
├── mapper/
└── EmployeeManagementApplication.java
```

---

This project was built while learning Java and Spring Boot, with a focus on REST API development, database operations, security and testing.