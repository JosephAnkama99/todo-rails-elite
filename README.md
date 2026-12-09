# TodoRails Elite — Task Management Web App

A full-stack task management application built with Spring Boot. Users register, log in, and manage daily tasks with a Thymeleaf-rendered UI, backed by a MySQL database and Spring Security for authentication.

![Java](https://img.shields.io/badge/Java-17%2B-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![MySQL](https://img.shields.io/badge/MySQL-8.x-orange)

## Features

- **User authentication** — registration with BCrypt-hashed passwords, form login, and logout via Spring Security
- **Task CRUD** — create, edit, complete, and delete tasks with title, description, and due date
- **Task views** — dashboard with today's tasks, pending tasks, and completed tasks
- **REST API** — JSON endpoints under `/api/tasks` and `/api/users` alongside the web UI
- **Centralized error handling** — `@ControllerAdvice` global handler with meaningful error messages
- **SLF4J logging** — request and exception logging across the service and controller layers
- **Bean validation** — `@NotBlank`/`@Size`/`@NotNull` constraints with custom error messages on task fields
- **Unit tests** — JUnit 5 + Mockito tests for the service, controller, and validation layers
- **Flash-message feedback** — registration errors (duplicate username/email) surfaced in the UI

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot (Web, Security, Data JPA, DevTools, Validation) |
| Template engine | Thymeleaf |
| Database | MySQL 8 |
| Build tool | Maven |
| Logging | SLF4J / Logback |

## Screenshots

| Dashboard | Task List |
|---|---|
| ![Dashboard](docs/Dashboard.png) | ![Task List](docs/TaskList.png) |

| Registration | Login |
|---|---|
| ![Registration](docs/registrationpage.png) | ![Login](docs/loginpage.png) |

## Getting Started

### Prerequisites

- Java 17 or later
- MySQL 8 running locally
- Git

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/JosephAnkama99/todo-rails-elite.git
   cd todo-rails-elite
   ```

2. Create your local configuration. The real `application.properties` is gitignored
   to keep database credentials out of version control. Copy the example and fill
   in your MySQL password:

   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   ```

   Then edit `spring.datasource.password=YOUR_MYSQL_PASSWORD`.

   The database (`todorails`) and its tables are created automatically on first
   run (`spring.jpa.hibernate.ddl-auto=update`).

3. Run the app (Maven wrapper, no Maven install needed):

   ```bash
   ./mvnw spring-boot:run        # macOS / Linux
   .\mvnw.cmd spring-boot:run    # Windows
   ```

4. Open [http://localhost:8080/register](http://localhost:8080/register), create an
   account, and start adding tasks.

## Project Structure

```
src/main/java/com/todo/rails/elite/starter/code/
├── Application.java          # Entry point
├── config/SecurityConfig.java # Spring Security filter chain, BCrypt encoder
├── controller/
│   ├── PageController.java    # Thymeleaf pages (/, /login, /tasks, ...)
│   ├── TaskController.java    # Task web + REST endpoints
│   ├── UserController.java    # User REST endpoints
│   └── auth/AuthController.java # Registration
├── exception/                 # @ControllerAdvice global handler
├── model/                     # JPA entities (Task, User, SecurityUser)
├── repository/                # Spring Data JPA repositories
└── service/                   # Business logic + JPA UserDetailsService
```

## Key Endpoints

| Method | Path | Purpose |
|---|---|---|
| GET | `/` | Dashboard (today / pending / completed tasks) |
| GET | `/login`, `/register` | Auth pages |
| POST | `/register` | Create account (redirects to login) |
| GET/POST | `/api/tasks/...` | Task REST API |
| GET/PUT/DELETE | `/api/users/...` | User REST API (authenticated) |

## Notes

- CSRF is disabled to simplify API usage — enable it before any production deployment.
- Passwords are stored BCrypt-hashed (strength 4 for fast local iteration; use 10+ in production).
