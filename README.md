# FraudShield – Financial Transaction Monitoring System

FraudShield is a full-stack financial transaction monitoring application developed using Java, Spring Boot, React, and MySQL. It helps monitor financial transactions, identify suspicious activities, and manage fraud alerts.

## Features

- Secure user login using JWT authentication.
- Password encryption using BCrypt.
- Role-based security.
- Customer management (CRUD operations).
- Bank account management (CRUD operations).
- Financial transaction monitoring.
- Automatic fraud risk detection.
- High-risk and medium-risk fraud alerts.
- Dashboard with transaction statistics.
- RESTful APIs.

## Technology Stack

**Backend**
- Java 17
- Spring Boot 4.0.10
- Spring Security
- Spring Data JPA
- Hibernate
- JWT Authentication
- Maven

**Database**
- MySQL 8

**Tools**
- Eclipse IDE
- Postman
- MySQL Workbench
- Git and GitHub

## Fraud Detection Rules

| Condition | Risk Level |
|---|---|
| Transaction amount above ₹50,000 | HIGH_RISK |
| Transaction amount above ₹25,000 | MEDIUM_RISK |
| Multiple transactions within a short time | HIGH_RISK |
| Transaction from an unusual location | MEDIUM_RISK |
| Multiple failed transactions | HIGH_RISK |

Low-risk transactions are counted separately and do not generate fraud alert records.

## Main API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/login` | User login |
| GET | `/api/customers` | Get customers |
| POST | `/api/customers` | Create customer |
| GET | `/api/accounts` | Get accounts |
| POST | `/api/accounts` | Create account |
| GET | `/api/transactions` | Get transactions |
| GET | `/api/fraud-alerts` | Get fraud alerts |

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE fraudshield_db;
```

Configure the following environment variables before starting the application:

- `DB_USERNAME` – Your MySQL username
- `DB_PASSWORD` – Your MySQL password
- `JWT_SECRET` – A secure secret key for JWT authentication

The application uses environment variables to keep database credentials and JWT secrets out of the source code.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/dhnshri26/FraudShield-Backend.git
```

2. Open the project in Eclipse IDE or another Java IDE.

3. Configure the database and environment variables.

4. Run the Spring Boot application.

5. Backend server:

```text
http://localhost:8080
```

## Project Purpose

This project demonstrates practical knowledge of Java Full Stack Development, REST API development, database integration, authentication, security, and transaction fraud monitoring.

## Author

Developed as a Java Full Stack Development project.
