# Microservices Employee Management System

A Spring Boot microservices-based Employee Management System built using Spring Cloud, JWT authentication, API Gateway, Eureka Service Discovery, Config Server, Resilience4j, and MySQL.

## 🚀 Features

- Employee Management
- Address Management
- User Registration and Authentication
- JWT-based Authentication and Authorization
- BCrypt Password Encryption
- API Gateway for centralized routing
- Eureka Service Discovery
- Spring Cloud Config Server
- Resilience4j Circuit Breaker
- MySQL Database Integration
- Spring Data JPA and Hibernate
- Centralized Exception Handling
- RESTful APIs

## 🏗️ Microservices Architecture

```text
                         Client / Postman
                                |
                                v
                       API Gateway :9090
                                |
                    JWT Authentication
                                |
                +---------------+---------------+
                |                               |
                v                               v
        Employee Service                 Address Service
             :8081                           :8082
                |                               |
                +---------------+---------------+
                                |
                              MySQL

                       Auth Service :8083
                                |
                         JWT Generation

                      Eureka Server :8761
                                |
                       Service Discovery

                      Config Server :8888
                                |
                 Centralized Configuration
```

## 📦 Services

| Service | Port | Purpose |
|---|---:|---|
| Config Server | 8888 | Centralized configuration |
| Eureka Server | 8761 | Service discovery |
| Employee Service | 8081 | Employee CRUD operations |
| Address Service | 8082 | Address management |
| Auth Service | 8083 | Registration, authentication and JWT generation |
| API Gateway | 9090 | Routing and JWT validation |

## 🛠️ Technologies Used

- Java 17
- Spring Boot
- Spring Cloud
- Spring Security
- Spring Cloud Gateway
- Netflix Eureka
- Spring Cloud Config
- JWT (JSON Web Token)
- Resilience4j
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman
- Git & GitHub

## 🔐 Authentication Flow

1. User registers through the Auth Service.
2. Password is encrypted using BCrypt before being stored.
3. User logs in using username and password.
4. Spring Security authenticates the credentials.
5. Auth Service generates a JWT token.
6. The client sends the JWT as a Bearer Token.
7. API Gateway validates the JWT.
8. Valid requests are forwarded to the appropriate microservice.
9. Invalid or expired tokens return an unauthorized response.

## 🔑 Environment Variables

Sensitive information is not hardcoded in the source code.

Configure these environment variables before running the project:

```text
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_secure_jwt_secret
```

The same `JWT_SECRET` must be configured for both:

```text
AUTH
API-GATEWAY
```

> Never commit actual database passwords, JWT secrets, or `.env` files to GitHub.

## 🗄️ Database Setup

The project uses MySQL.

Create the database:

```sql
CREATE DATABASE employee_management_db;
```

Main tables include:

```text
employees
address
users
```

Make sure MySQL is running before starting the database-dependent services.

## ⚙️ Centralized Configuration

Spring Cloud Config is used for centralized configuration.

Configuration repository:

```text
https://github.com/vineetyadav2706/microservices-config
```

It contains common and service-specific configurations.

## ▶️ Running the Project

Start the applications in this order:

```text
1. ConfigServerApplication
2. EurekaServerApplication
3. EmployeeApplication
4. AddressApplication
5. AuthApplication
6. ApiGatewayApplication
```

Make sure MySQL is running before starting Employee, Address and Auth services.

## 🔑 Authentication APIs

### Register User

```http
POST http://localhost:8083/auth/register-user
```

Example:

```json
{
  "firstName": "Test",
  "lastName": "User",
  "email": "user@example.com",
  "username": "testuser",
  "password": "Test@12345",
  "roles": "ADMIN,NORMAL"
}
```

### Generate JWT Token

```http
POST http://localhost:8083/auth/generate-token
```

Example:

```json
{
  "username": "testuser",
  "password": "Test@12345"
}
```

After successful authentication, use the generated token as:

```text
Authorization: Bearer <JWT_TOKEN>
```

## 🌐 API Gateway

Protected APIs can be accessed through port `9090`.

Example:

```http
GET http://localhost:9090/employees/all
```

A valid JWT Bearer Token is required.

## 🛡️ Circuit Breaker

Resilience4j Circuit Breaker is configured for Employee and Address services.

This helps prevent cascading failures when a downstream microservice becomes unavailable or unresponsive.

## 🧪 API Testing

A Postman collection is included in the repository:

```text
Microservice Project.postman_collection.json
```

It contains requests for:

- Authentication
- Employee APIs
- Address APIs
- API Gateway endpoints

Generate a fresh JWT before testing protected endpoints.

## 📂 Project Structure

```text
MICROSERVICES_PROJECT
├── ADDRESS
├── API-GATEWAY
├── AUTH
├── CONFIG-SERVER
├── EMPLOYEE
├── EUREKA-SERVER
├── Microservice Project.postman_collection.json
├── .gitignore
└── README.md
```

## 👨‍💻 Author

**Vineet Yadav**

Java | Spring Boot | Microservices | REST APIs
