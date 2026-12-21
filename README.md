# Student CRUD Operation
A Spring Boot REST API for creating and managing student records. The application supports standard CRUD operations, plus soft deletion using a `deleted` flag.
## Features
- Create a student
- Get a student by ID
- Get all active students
- Update student details
- Permanently delete a student
- Soft delete a student
- Store student data in a MySQL database
## Tech Stack
- Java 25
- Spring Boot 4.2.0
- Spring Web
- Spring Data JPA
- MySQL
- Maven
## Project Structure
```text
CrudOperations/
└── CrudOperations/
    ├── src/
    │   ├── main/
    │   │   ├── java/com/example/CrudOperations/
    │   │   └── resources/application.properties
    │   └── test/
    ├── mvnw
    ├── mvnw.cmd
    └── pom.xml
```
## Student Fields
| Field | Type | Description |
|---|---|---|
| `id` | `Long` | Auto-generated student ID |
| `name` | `String` | Student name |
| `age` | `Integer` | Student age |
| `email` | `String` | Student email address |
| `rollNo` | `Integer` | Student roll number |
| `subject` | `String` | Student subject |
| `deleted` | `Boolean` | Soft-delete status |
## Prerequisites
- JDK 25
- Maven-compatible environment
- MySQL Server
- An IDE or terminal
## Database Setup
Create a MySQL database:
```sql
CREATE DATABASE student_crud_db;
```
Update the database settings in `CrudOperations/CrudOperations/src/main/resources/application.properties` with your local MySQL credentials:
```properties
server.port=8081
spring.datasource.url=jdbc:mysql://localhost:3306/student_crud_db
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
```
Spring Data JPA uses `spring.jpa.hibernate.ddl-auto=update`, so it can create or update the `Student` table automatically.
## Run the Application
Open a terminal in the Maven project directory:
```bash
cd CrudOperations/CrudOperations
```
On Linux or macOS:
```bash
./mvnw spring-boot:run
```
On Windows:
```bat
mvnw.cmd spring-boot:run
```
The API will be available at:
```text
http://localhost:8081/api/students
```
## API Endpoints
Base URL: `http://localhost:8081/api/students`
| Method | Endpoint | Query Parameter | Description |
|---|---|---|---|
| `POST` | `/` | - | Create a student |
| `GET` | `/get` | `id` | Get one active student |
| `GET` | `/getAll` | - | Get all active students |
| `PUT` | `/update` | `id` | Update a student |
| `DELETE` | `/delete` | `id` | Permanently delete a student |
| `PATCH` | `/delete-soft` | `id` | Mark a student as deleted |
## Example Request
### Create a Student
```bash
curl -X POST http://localhost:8081/api/students \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Pratik",
    "age": 21,
    "email": "pratik@example.com",
    "rollNo": 101,
    "subject": "Computer Science"
  }'
```
### Get a Student
```bash
curl "http://localhost:8081/api/students/get?id=1"
```
### Get All Students
```bash
curl http://localhost:8081/api/students/getAll
```
### Update a Student
```bash
curl -X PUT "http://localhost:8081/api/students/update?id=1" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Pratik Shete",
    "age": 22,
    "email": "pratik@example.com",
    "rollNo": 101,
    "subject": "Software Engineering"
  }'
```
### Permanently Delete a Student
```bash
curl -X DELETE "http://localhost:8081/api/students/delete?id=1"
```
### Soft Delete a Student
```bash
curl -X PATCH "http://localhost:8081/api/students/delete-soft?id=1"
```
Soft-deleted records remain in the database, but are excluded from `get` and `getAll` responses.
## Build the Project
```bash
cd CrudOperations/CrudOperations
./mvnw clean package
```
## Author
Pratik Shete
