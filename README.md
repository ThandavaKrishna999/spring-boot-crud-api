# Employee Management REST API

A RESTful API built using **Java and Spring Boot** to manage employee records. The application supports basic CRUD (Create, Read, Update, Delete) operations through HTTP endpoints.

## Features

- Create a new employee.
- Retrieve all employees.
- Retrieve an employee by ID.
- Update employee details.
- Delete an employee.
- Layered architecture using Controller, Service, and Repository.
- Constructor-based Dependency Injection.
- DTO-based data transfer.
- HTTP status codes using `ResponseEntity`.

## Technologies Used

- Java
- Spring Boot
- Spring Web
- Maven
- Postman
- HashMap (in-memory data storage)

## Project Structure

```text
employee-management/
│
└── src/
    └── main/
        └── java/
            └── com/example/employeemanagement/
                │
                ├── controller/
                │   └── EmployeeController.java
                │
                ├── service/
                │   └── EmployeeService.java
                │
                ├── repository/
                │   └── EmployeeRepository.java
                │
                ├── dto/
                │   └── EmployeeDTO.java
                │
                └── EmployeeManagementApplication.java
```

## API Endpoints

Base URL: `http://localhost:8080`

| HTTP Method | Endpoint | Description | Status Code |
|---|---|---|---|
| POST | `/employees` | Create an employee | 201 Created |
| GET | `/employees` | Retrieve all employees | 200 OK |
| GET | `/employees/{id}` | Retrieve employee by ID | 200 OK |
| PUT | `/employees/{id}` | Update employee details | 200 OK |
| DELETE | `/employees/{id}` | Delete an employee | 204 No Content |

## Example Requests

### 1. Create an Employee

**POST** `/employees`

Request Body:

```json
{
    "id": 1,
    "name": "John",
    "department": "IT"
}
```

### 2. Get All Employees

**GET** `/employees`

### 3. Get Employee by ID

**GET** `/employees/1`

### 4. Update Employee

**PUT** `/employees/1`

Request Body:

```json
{
    "id": 1,
    "name": "John Smith",
    "department": "Engineering"
}
```

### 5. Delete Employee

**DELETE** `/employees/1`

## How to Run

1. Clone the repository:

   ```bash
   git clone <https://github.com/ThandavaKrishna999/spring-boot-crud-api.git>
   ```

2. Navigate to the project directory:

   ```bash
   cd employee-management
   ```

3. Run the application using Maven:

   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows:

   ```bash
   mvnw.cmd spring-boot:run
   ```

4. The application starts at:

   ```text
   http://localhost:8080
   ```

5. Use Postman to test the API endpoints.

## Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests and returns HTTP responses.
- **Service Layer:** Contains business logic and handles application operations.
- **Repository Layer:** Manages employee data storage and retrieval.
- **DTO Layer:** Defines the employee data structure exchanged through the API.

## Current Limitations

- Employee records are stored in an in-memory `HashMap`.
- Data is not persistent and will be lost when the application restarts.
- Database integration and input validation are not implemented yet.

## Future Improvements

- Integrate MySQL using Spring Data JPA and Hibernate.
- Implement input validation.
- Add centralized exception handling.
- Implement proper HTTP error responses.
- Add unit and integration tests.

---

**Project:** Employee Management REST API  
**Purpose:** Learning and implementing REST API development using Java and Spring Boot.
