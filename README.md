# Spring Security CRUD API

A RESTful CRUD API built with **Java and Spring Boot**, with **Spring Security Basic Authentication** and role-based authorization.

This project was built to understand how Spring Security protects REST endpoints and how different users can have different levels of access.

## Features

* User CRUD operations
* Spring Security authentication
* Basic Authentication
* Role-based authorization
* Admin and User roles
* Password authentication
* Spring Data JPA
* H2 in-memory database
* DTOs
* Service and Repository layers
* Input validation
* RESTful API endpoints

## Technologies

* Java 17
* Spring Boot 4.1.0
* Spring Security
* Spring Data JPA
* Hibernate
* H2 Database
* Lombok
* Maven

## Authentication

The API uses **HTTP Basic Authentication**.

Two roles are used:

* `ADMIN` — access to administrative operations
* `USER` — access to permitted user operations

Authentication can be provided through Postman using:

**Authorization → Basic Auth**

The API also supports sending credentials through the `Authorization` header.

> Credentials used during development are for testing purposes only and should not be used in production.

## API Endpoints

| Method | Endpoint             | Description      |
| ------ | -------------------- | ---------------- |
| GET    | `/api/v1/users`      | Get all users    |
| GET    | `/api/v1/users/{id}` | Get a user by ID |
| POST   | `/api/v1/users`      | Create a user    |
| PUT    | `/api/v1/users/{id}` | Update a user    |
| DELETE | `/api/v1/users/{id}` | Delete a user    |

Access to endpoints is controlled by Spring Security based on the authenticated user's role.

## Project Structure

```text
src
└── main
    └── java
        └── spring_security
            ├── config
            ├── controller
            ├── dto
            ├── entity
            ├── mapper
            ├── repository
            ├── service
            └── SpringSecurityApplication.java
```

## Database

The project uses an **H2 in-memory database** with Spring Data JPA and Hibernate for persistence.

The database is automatically created when the application starts.

## Running the Application

Clone the repository:

```bash
git clone https://github.com/YOUR_USERNAME/spring-security-crud-api.git
```

Navigate into the project:

```bash
cd spring-security-crud-api
```

Run the application:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## Testing

The endpoints can be tested using **Postman**.

For protected endpoints:

1. Select the request.
2. Open the **Authorization** tab.
3. Select **Basic Auth**.
4. Enter the username and password.
5. Send the request.

## What I Learned

Through this project, I practiced:

* Configuring Spring Security
* Understanding authentication vs authorization
* Working with Basic Authentication
* Implementing roles and permissions
* Protecting REST endpoints
* Integrating Spring Security with a CRUD API
* Working with Spring Data JPA
* Structuring a Spring Boot application using layers
* Testing secured endpoints with Postman

## Future Improvements

* Replace Basic Authentication with JWT authentication
* Add refresh tokens
* Improve exception handling
* Add password encoding with BCrypt
* Add more granular endpoint permissions
* Dockerize the application

## Author

**Sadaf Jabbar**
