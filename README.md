# Spring Security Role-Based Access Control

A small Spring Boot REST API demonstrating HTTP Basic authentication and role-based authorization with Spring Security.

## Features

- In-memory users with `USER` and `ADMIN` roles
- BCrypt password encoding
- Public and role-protected REST endpoints
- Method-level authorization with `@PreAuthorize`

## Requirements

- Java 21

The Maven wrapper is included, so a separate Maven installation is not required.

## Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS or Linux:

```bash
./mvnw spring-boot:run
```

The application starts at `http://localhost:8080`.

## Demo accounts

| Username | Password | Role |
| --- | --- | --- |
| `user` | `user` | `USER` |
| `admin` | `admin` | `ADMIN` |

These are demo credentials defined in the application configuration. Do not use them in a deployed application.

## API endpoints

| Method | Path | Access | Description |
| --- | --- | --- | --- |
| `GET` | `/api/about` | Public | Returns a welcome message |
| `GET` | `/api/balance` | `USER` | Returns the account balance |
| `POST` | `/api/close` | `ADMIN` | Closes the account |

Protected endpoints use HTTP Basic authentication. For example:

```bash
curl -u user:user http://localhost:8080/api/balance
curl -u admin:admin -X POST http://localhost:8080/api/close
```

## Run tests

On Windows:

```powershell
.\mvnw.cmd test
```

On macOS or Linux:

```bash
./mvnw test
```

## Security note

This project is a learning example. It disables CSRF protection and uses hard-coded demo accounts; review the security configuration and replace these choices before using the application beyond local development.
