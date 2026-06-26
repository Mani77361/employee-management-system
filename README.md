# Employee Management System (EMS)

## Project Overview
Employee Management System developed using Spring Boot.

This project provides REST APIs to manage employees and departments with authentication and authorization.

---

## Features

✔ Employee CRUD Operations  
✔ Department Management  
✔ DTO Implementation  
✔ Validation  
✔ Global Exception Handling  
✔ Swagger Documentation  
✔ JWT Authentication  
✔ Role Based Authorization  
✔ Pagination  
✔ Employee Search  

---

## Technologies Used

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- PostgreSQL
- Maven
- Swagger OpenAPI
- JWT
- Lombok

---

## API Endpoints

### Authentication

POST /auth/login

---

### Employee

GET /employees

GET /employees/{id}

POST /employees

PUT /employees/{id}

DELETE /employees/{id}

GET /employees/search?name=

---

## Database

PostgreSQL

Database Name:

employ

---

## Swagger URL

http://localhost:8080/swagger-ui/index.html

---

## Run Project

Clone:

```bash
git clone YOUR_REPO_LINK
```

Run:

```bash
mvn spring-boot:run
```

---

## Author

Mani S
Java Developer