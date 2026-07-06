# 💰 Expense Tracker - Secure Full Stack Expense Management System

A production-style **Expense Tracker** built using **Spring Boot, Spring Security, JWT Authentication, PostgreSQL, and REST APIs**. The application enables users to securely manage personal expenses, monitor spending habits, and analyze financial data through dashboard analytics.

This project follows **industry-standard layered architecture**, RESTful API design, secure authentication practices, and clean coding principles. It is designed as a portfolio project to demonstrate backend development skills expected in modern Java/Spring Boot applications.

---

# 🚀 Features

## 🔐 Authentication & Security
- User Registration
- User Login
- JWT Authentication
- Spring Security
- BCrypt Password Encryption
- Protected REST APIs
- Stateless Authentication
- Custom UserDetails & UserDetailsService

---

## 💳 Expense Management
- Create Expense
- Update Expense
- Delete Expense
- Get Expense by ID
- Get All Expenses
- User-specific Expense Management
- Request Validation

---

## 📊 Dashboard Analytics
- Dashboard Summary
- Total Expenses
- Total Transactions
- Highest Expense
- Average Expense
- Category-wise Expense Summary

---

## ⚙️ Backend Features
- Layered Architecture
- RESTful API Design
- Spring Data JPA
- Hibernate ORM
- PostgreSQL Integration
- DTO Pattern
- Global Exception Handling
- Custom Exception Classes
- API Response Wrapper
- Logging (SLF4J)
- Swagger / OpenAPI Documentation

---

# 🛠️ Tech Stack

## Backend
- Java 22
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok

## Frontend *(Coming Soon)*
- React.js
- React Router
- Axios
- Material UI
- Recharts

## Tools
- IntelliJ IDEA
- Postman
- pgAdmin
- Git & GitHub

---

# 🏗️ Project Architecture

```
Client (Postman / React)
        │
        ▼
Controllers
        │
        ▼
Services
        │
        ▼
Repositories
        │
        ▼
PostgreSQL Database
```

Package Structure

```
expense-tracker-backend
│
├── config
├── controller
├── dto
├── entity
├── exception
├── jwt
├── repository
├── security
├── service
│   └── impl
├── resources
└── ExpenseTrackerBackendApplication
```

---

# 🗄️ Database Design

## User

| Field | Type |
|---------|---------|
| id | Long |
| name | String |
| email | String |
| password | String |

---

## Expense

| Field | Type |
|---------|---------|
| id | Long |
| title | String |
| amount | BigDecimal |
| category | String |
| expenseDate | LocalDate |
| description | String |
| user | Many-to-One |

---

# 📡 REST APIs

## Authentication

| Method | Endpoint | Description |
|---------|---------------------|-------------------------|
| POST | `/api/auth/register` | Register User |
| POST | `/api/auth/login` | Login & Generate JWT |

---

## Expenses

| Method | Endpoint |
|---------|-----------------------------|
| POST | `/api/expenses` |
| GET | `/api/expenses/{id}` |
| GET | `/api/expenses/user/{userId}` |
| PUT | `/api/expenses/{id}` |
| DELETE | `/api/expenses/{id}` |

---

## Dashboard

| Method | Endpoint |
|---------|-----------------------------------|
| GET | `/api/dashboard/summary` |
| GET | `/api/dashboard/category-summary` |

---

# 🔐 Authentication

All protected APIs require a JWT token.

Example Header:

```http
Authorization: Bearer <JWT_TOKEN>
```

The token is generated after successful login and must be included in subsequent requests.

---

# ▶️ Running the Project

## Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/expense-tracker-backend.git
```

## Configure PostgreSQL

Create a database named:

```
expense_tracker_db
```

Update:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
```

---

## Run Application

Run:

```
ExpenseTrackerBackendApplication.java
```

Application:

```
http://localhost:8081
```

Swagger:

```
http://localhost:8081/swagger-ui/index.html
```

---

# 📋 Example Login Response

```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "<JWT_TOKEN>",
    "userId": 1,
    "name": "John Doe",
    "email": "john@example.com"
  }
}
```

---

# 🌟 Highlights

- Secure JWT Authentication
- Stateless REST APIs
- Spring Security Integration
- Dashboard Analytics
- Clean Layered Architecture
- DTO Pattern
- Exception Handling
- Input Validation
- PostgreSQL Persistence
- Production-style Project Structure

---

# 🚀 Future Enhancements

- Monthly Expense Summary
- Expense Search & Filtering
- Pagination & Sorting
- Budget Management
- Charts & Graphs
- Export Reports (CSV/PDF)
- Docker Support
- Unit & Integration Testing
- CI/CD Pipeline
- Cloud Deployment (AWS / Render)

---

# 📚 Learning Outcomes

This project demonstrates practical experience with:

- Java 22
- Spring Boot
- Spring Security
- JWT Authentication
- BCrypt Password Encoding
- REST API Development
- Hibernate ORM
- Spring Data JPA
- PostgreSQL
- DTO Pattern
- Exception Handling
- Dependency Injection
- Validation
- Logging
- Swagger/OpenAPI
- Layered Architecture
- Git & GitHub

---

# 👩‍💻 Author

**Bindu Bhargavi Palam**

Master's in Computer Science | Full Stack Java Developer

LinkedIn:
https://www.linkedin.com/in/palam-bindu-bhargavi-68503b229/

---

⭐ If you found this project helpful, consider giving it a ⭐ on GitHub!
