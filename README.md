# Task Manager Backend

A Spring Boot backend for the Task Manager application. It provides secure authentication, task management APIs, and data persistence using PostgreSQL.

## Features

* User Registration and Login
* JWT-based Authentication
* Create, Read, Update, and Delete Tasks
* Task Status Management

  * Todo
  * In Progress
  * Done
* Password Encryption using BCrypt
* Request Validation
* Rate Limiting for Authentication Endpoints
* PostgreSQL Database Integration
* RESTful API Design

## Tech Stack

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* PostgreSQL
* JWT Authentication
* Maven

## Project Structure

```text
src/main/java
├── controller
├── service
├── repository
├── entity
├── dto
├── security
├── exception
└── config
```

## API Endpoints

### Authentication

| Method | Endpoint           | Description         |
| ------ | ------------------ | ------------------- |
| POST   | /api/auth/register | Register a new user |
| POST   | /api/auth/login    | Authenticate user   |

### Tasks

| Method | Endpoint        | Description                      |
| ------ | --------------- | -------------------------------- |
| GET    | /api/tasks      | Get all tasks for logged-in user |
| POST   | /api/tasks      | Create a new task                |
| PUT    | /api/tasks/{id} | Update a task                    |
| DELETE | /api/tasks/{id} | Delete a task                    |

## Environment Variables

Create the following variables before running the application:

```env
SPRING_DATASOURCE_URL=
SPRING_DATASOURCE_USERNAME=
SPRING_DATASOURCE_PASSWORD=

APP_JWT_SECRET=

APP_CORS_ALLOWED_ORIGINS=
```

## Running Locally

Clone the repository:

```bash
git clone https://github.com/Sreenivasulu-03/TaskManager-Backend
```

Navigate to the project:

```bash
cd TaskManager-Backend
```

Install dependencies and run:

```bash
./mvnw spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

## Deployment

Backend Live URL:

```text
https://taskmanager-backend-production-d948.up.railway.app/api
```

The application is deployed on Railway and connected to a managed PostgreSQL database.

## Security Considerations

* JWT-based stateless authentication
* BCrypt password hashing
* Input validation using Jakarta Validation
* Environment-based configuration
* Protected task endpoints
* User-specific task access control
* Rate limiting on authentication requests

## Assumptions and Trade-offs

* Each task belongs to a single user.
* JWT authentication was chosen for simplicity and scalability.
* PostgreSQL was selected for reliable relational data storage.
* The focus was on delivering a complete and maintainable implementation rather than adding unnecessary complexity.

## Future Improvements

* Refresh Tokens
* Email Verification
* Password Reset Flow
* Task Search and Filtering
* Docker Support
* Automated Testing Pipeline
