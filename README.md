# 👨‍💼 Employee Management System – Spring Boot

An **Employee Management System** built with **Java and Spring Boot**. It provides REST APIs to add, view, update, delete and search employees, and to organize them by department.

Built by **Vetrivel Balakrishnan** ([@Vetri-45](https://github.com/Vetri-45)).

## ✨ Features

- **Employee CRUD:** add, view, update and delete employees
- **Search** employees by name or department
- **Department management**
- **Validation:** required fields, valid email, positive salary
- **Unique email:** blocks duplicate employees
- **Global exception handling** with clear error messages
- Layered architecture: Controller → Service → Repository

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3 | Application framework |
| Spring Web | REST APIs |
| Spring Data JPA (Hibernate) | Database access |
| MySQL / H2 | Database |
| Bean Validation | Input validation |
| Maven | Build tool |
| Postman | API testing |

## 📁 Project Structure

```
employee-management-system/
├── src/main/java/com/example/ems/
│   ├── EmployeeManagementApplication.java
│   ├── controller/
│   │   ├── EmployeeController.java
│   │   └── DepartmentController.java
│   ├── service/
│   │   ├── EmployeeService.java
│   │   └── DepartmentService.java
│   ├── repository/
│   │   ├── EmployeeRepository.java
│   │   └── DepartmentRepository.java
│   ├── model/
│   │   ├── Employee.java
│   │   └── Department.java
│   └── exception/
│       ├── ResourceNotFoundException.java
│       └── GlobalExceptionHandler.java
├── src/main/resources/
│   └── application.properties
└── pom.xml
```

## 🗄️ Data Model

**Employee**

| Field | Type | Example |
|---|---|---|
| id | Long | 1 |
| firstName | String | Arun |
| lastName | String | Kumar |
| email | String | arun.kumar@example.com |
| phone | String | 9876543210 |
| designation | String | Software Engineer |
| salary | Double | 45000.0 |
| dateOfJoining | LocalDate | 2024-06-15 |
| department | Department (many-to-one) | Engineering |

**Department**: `id`, `name`, `location`

## 🔗 API Endpoints

Base URL: `http://localhost:8080`

### Employees

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get an employee by id |
| POST | `/api/employees` | Add an employee |
| PUT | `/api/employees/{id}` | Update an employee |
| DELETE | `/api/employees/{id}` | Delete an employee |
| GET | `/api/employees/search?name=arun` | Search by name |
| GET | `/api/employees/department/{deptId}` | Employees in a department |

### Departments

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/departments` | Get all departments |
| POST | `/api/departments` | Add a department |
| PUT | `/api/departments/{id}` | Update a department |
| DELETE | `/api/departments/{id}` | Delete a department |

## 📬 Example Requests

**Add an employee**: `POST /api/employees`
```json
{
  "firstName": "Arun",
  "lastName": "Kumar",
  "email": "arun.kumar@example.com",
  "phone": "9876543210",
  "designation": "Software Engineer",
  "salary": 45000.0,
  "dateOfJoining": "2024-06-15",
  "department": { "id": 1 }
}
```
Response `201 Created`:
```json
{
  "id": 1,
  "firstName": "Arun",
  "lastName": "Kumar",
  "email": "arun.kumar@example.com",
  "designation": "Software Engineer",
  "salary": 45000.0,
  "department": { "id": 1, "name": "Engineering", "location": "Chennai" }
}
```

**Employee not found**: `GET /api/employees/99`
```json
{ "status": 404, "message": "Employee not found with id 99" }
```

**Invalid input**
```json
{ "status": 400, "errors": { "email": "must be a valid email", "salary": "must be greater than 0" } }
```

## ⚙️ Setup and Run

### Prerequisites
- JDK 17 or newer
- Maven (or the included `mvnw` wrapper)
- MySQL (optional; H2 works without installing anything)

### 1. Clone
```bash
git clone https://github.com/Vetri-45/employee-management-system.git
cd employee-management-system
```

### 2. Configure the database
Edit `src/main/resources/application.properties`.

**MySQL**
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```
Create the database first:
```sql
CREATE DATABASE employeedb;
```

**H2 (in-memory, no install)**
```properties
spring.datasource.url=jdbc:h2:mem:employeedb
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```
The H2 console is at <http://localhost:8080/h2-console>.

### 3. Run
```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / Mac
./mvnw spring-boot:run
```

The API starts at **http://localhost:8080**.

## 🧪 Testing

1. Add a department: `POST /api/departments`
2. Add employees: `POST /api/employees`
3. List, search, update and delete them with the endpoints above

```bash
curl http://localhost:8080/api/employees
```

## 🔮 Future Improvements

- Login with roles (Admin / HR / Employee) using Spring Security + JWT
- Pagination and sorting
- Attendance and leave management
- Payroll and salary slips (PDF)
- Swagger / OpenAPI documentation
- Frontend with React or Angular

## 📄 License

This project is open source under the [MIT License](LICENSE).
