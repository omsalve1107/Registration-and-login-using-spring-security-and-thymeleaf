# Registration and Login System

A Spring Boot web application demonstrating user registration and login using Spring Security, Thymeleaf, Spring Data JPA, and MySQL.

## Technology Stack

- Java 17
- Spring Boot
- Spring Security
- Thymeleaf
- Spring Data JPA / Hibernate
- MySQL
- Maven

## Features

- User registration
- User login and logout
- Spring Security authentication
- Password encoding configuration
- Server-rendered pages using Thymeleaf
- MySQL persistence through Spring Data JPA

## Prerequisites

- JDK 17 or later
- MySQL Server
- Maven (or use the included Maven Wrapper)

## Database Setup

Create the database in MySQL:

```sql
CREATE DATABASE register_login;
```

## Configure Database Credentials

The application reads database settings from environment variables. No real database password is stored in this repository.

Set the following environment variables before starting the application.

### Windows PowerShell

```powershell
$env:DB_URL="jdbc:mysql://localhost:3306/register_login"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"
```

Replace `root` and `your_mysql_password` with the username and password configured on your local MySQL installation.

### macOS / Linux

```bash
export DB_URL="jdbc:mysql://localhost:3306/register_login"
export DB_USERNAME="root"
export DB_PASSWORD="your_mysql_password"
```

## Run the Application

From the project root, run:

### Windows

```powershell
.\mvnw.cmd spring-boot:run
```

### macOS / Linux

```bash
./mvnw spring-boot:run
```

The application is configured to use port **2031**. Open:

http://localhost:2031

## Build

```bash
./mvnw clean package
```

On Windows, use:

```powershell
.\mvnw.cmd clean package
```

## Security Note

- Never commit real passwords, API keys, or other secrets.
- Keep local credentials in environment variables or an untracked `.env` file.
- If a credential was previously shared publicly, rotate it; deleting it from the latest commit does not remove it from Git history.
