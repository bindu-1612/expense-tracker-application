# 💰 Expense Tracker - Full Stack Application

A production-style **Full Stack Expense Tracker** application built using **Spring Boot**, **React**, **PostgreSQL**, and **REST APIs**. This application enables users to securely manage their daily expenses, categorize transactions, monitor spending habits, and visualize financial insights through an interactive dashboard.

The project follows **industry-standard layered architecture**, clean coding principles, and modern backend development practices, making it an excellent portfolio project for demonstrating full-stack development skills.

---

## 🚀 Features

### ✅ Completed
- User Registration
- Layered Architecture (Controller → Service → Repository)
- RESTful API Development
- PostgreSQL Integration
- Spring Data JPA
- Input Validation
- Global Exception Handling
- Spring Security Configuration
- Lombok Integration

### 🚧 In Progress
- User Login
- Password Encryption (BCrypt)
- JWT Authentication
- Expense CRUD Operations
- Category Management
- Dashboard & Monthly Reports
- Search & Filter Expenses
- Budget Tracking
- Profile Management

---

## 🛠️ Tech Stack

### Backend
- Java 21/22
- Spring Boot
- Spring Data JPA
- Spring Security
- Hibernate
- PostgreSQL
- Maven
- Lombok

### Frontend *(Coming Soon)*
- React.js
- React Router
- Axios
- CSS

### Tools
- IntelliJ IDEA
- VS Code
- Postman
- Git & GitHub
- pgAdmin

---

## 📂 Project Structure

```
expense-tracker-backend
│
├── controller
├── service
│   └── impl
├── repository
├── entity
├── dto
├── exception
├── config
├── resources
└── ExpenseTrackerBackendApplication
```

---

## 🗄️ Database Schema

### Users

| Column | Type |
|----------|---------|
| id | Long |
| name | String |
| email | String |
| password | String |
| created_at | Timestamp |

---

### Expenses

| Column | Type |
|----------|---------|
| id | Long |
| title | String |
| amount | Decimal |
| category | String |
| expense_date | Date |
| description | String |
| user_id | Foreign Key |

---

## 📡 REST APIs

### Authentication

| Method | Endpoint | Description |
|----------|----------------------|------------------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login *(Coming Soon)* |

### Expenses *(Coming Soon)*

| Method | Endpoint |
|----------|--------------------|
| GET | `/api/expenses` |
| POST | `/api/expenses` |
| PUT | `/api/expenses/{id}` |
| DELETE | `/api/expenses/{id}` |

---

## ▶️ Running the Project

### Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/expense-tracker-backend.git
```

### Configure PostgreSQL

Create a PostgreSQL database:

```
expense_tracker_db
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/expense_tracker_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
```

---

### Run the Application

Run:

```
ExpenseTrackerBackendApplication.java
```

Application runs on:

```
http://localhost:8081
```

---

## 🧪 API Testing

Use **Postman** to test the APIs.

Example:

```
POST /api/auth/register
```

Request Body:

```json
{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "Password123"
}
```

---

## 📈 Future Enhancements

- JWT Authentication
- BCrypt Password Encryption
- Role-Based Authorization
- Expense Analytics Dashboard
- Charts & Graphs
- Budget Management
- Export Reports (CSV/PDF)
- Docker Support
- Unit Testing
- Swagger API Documentation
- CI/CD Pipeline
- Cloud Deployment

---

## 📚 Learning Outcomes

This project demonstrates practical experience with:

- Spring Boot
- REST API Development
- Layered Architecture
- Dependency Injection
- Spring Data JPA
- Hibernate ORM
- PostgreSQL
- Exception Handling
- Request Validation
- Spring Security
- Git Version Control
- Backend Best Practices

---

## 👨‍💻 Author

**Bindu Bhargavi Palam**

Master's in Computer Science | Full Stack Java Developer

LinkedIn: https://www.linkedin.com/in/palam-bindu-bhargavi-68503b229/

---

⭐ If you found this project helpful, consider giving it a star!
