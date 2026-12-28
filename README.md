# 🍅 Tomato – Food Delivery Application

A food delivery backend built using **Java 21, Spring Boot, PostgreSQL, Redis, and RabbitMQ**, with a React-based frontend deployed on Vercel.

## 🌐 Project Links

- **Live Frontend:** https://tomato-delivery-nine.vercel.app/
- **GitHub Repository:** https://github.com/SanketB7/tomato-delivery

> Note: The frontend is currently deployed independently and is not yet integrated with the hosted backend.

## 📌 Project Overview

Tomato is a food delivery application designed to provide a foundation for managing users, authentication, and food orders.

The backend follows a modular Spring Boot architecture and uses supporting infrastructure services for database persistence, caching, and asynchronous messaging.

## 🎯 Objectives

- Implement secure user authentication using JWT.
- Support role-based access control.
- Manage food delivery orders.
- Use PostgreSQL for persistent data storage.
- Integrate Redis for caching and related infrastructure needs.
- Integrate RabbitMQ for asynchronous messaging.
- Provide a frontend interface for the application.

## 🛠️ Technology Stack

| Component | Technology |
|---|---|
| Backend | Java 21 |
| Framework | Spring Boot 3.5 |
| Build Tool | Maven |
| Database | PostgreSQL 16 |
| Caching | Redis 7 |
| Message Broker | RabbitMQ |
| Frontend | React, Vite |
| API Testing | Postman |
| Containerization | Docker, Docker Compose |
| Frontend Deployment | Vercel |

## 🏗️ High-Level Architecture

```text
                 React Frontend
                  (Vercel)
                      |
                      |
                REST API Requests
                      |
                      v
             Spring Boot Backend
                      |
          +-----------+-----------+
          |           |           |
          v           v           v
      PostgreSQL    Redis      RabbitMQ
       Database     Cache     Message Broker
```

## ✨ Implemented Features

- User registration.
- User login and JWT-based authentication.
- Role-based authorization.
- User profile and authentication endpoints.
- Food order creation and retrieval.
- Idempotency support for order creation.
- PostgreSQL database integration.
- Redis connectivity.
- RabbitMQ integration.
- Docker Compose configuration for local infrastructure.

## 📂 Project Structure

```text
tomato-delivery/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/tomato/delivery/
│       └── resources/
│           └── application.yml
│
├── frontend/
│   ├── src/
│   ├── index.html
│   ├── package.json
│   └── vite.config.js
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
├── .gitignore
└── README.md
```

## ⚙️ Prerequisites

Install the following before running the project:

- Java 21
- Maven 3.9+
- Docker Desktop
- Git
- Node.js and npm (for frontend development)

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/SanketB7/tomato-delivery.git
cd tomato-delivery
```

### 2. Configure environment variables

Create a `.env` file in the project root.

Example local development configuration:

```env
POSTGRES_PASSWORD=your_postgres_password
RABBITMQ_PASSWORD=your_rabbitmq_password
```

Do not commit your actual `.env` file or production secrets.

### 3. Start infrastructure services

```bash
docker compose up -d
```

This starts the configured PostgreSQL, Redis, and RabbitMQ containers.

### 4. Configure application environment variables

Configure the following variables in your IDE run configuration or environment:

```env
DB_URL=jdbc:postgresql://localhost:5433/tomato_db
DB_USERNAME=tomato_user
DB_PASSWORD=your_postgres_password

REDIS_HOST=localhost
REDIS_PORT=6379
REDIS_PASSWORD=

RABBITMQ_HOST=localhost
RABBITMQ_PORT=5672
RABBITMQ_USERNAME=tomato_user
RABBITMQ_PASSWORD=your_rabbitmq_password

JWT_SECRET=your_secure_jwt_secret
EVAL_ENABLED=false
```

Use values matching your local Docker configuration.

### 5. Run the backend

Using Maven:

```bash
mvn spring-boot:run
```

The backend is configured to use port `8080` by default.

### 6. Run the frontend

Open a separate terminal:

```bash
cd frontend
npm install
npm run dev
```

Vite will display the local frontend URL in the terminal.

## 🔗 API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/users/register` | Register a user |
| POST | `/api/auth/login` | Authenticate a user |
| GET | `/api/auth/me` | Get authenticated user details |
| GET | `/api/auth/admin-check` | Check admin authorization |
| POST | `/api/orders` | Create an order |
| GET | `/api/orders/{id}` | Retrieve an order |

Authentication-protected endpoints require a valid JWT token.

## 🧪 Testing

The backend APIs can be tested using Postman.

Testing includes:
- User registration and login.
- JWT authentication.
- Role-based access control.
- Order creation.
- Idempotent order creation requests.
- Database and infrastructure connectivity.

## 🚧 Future Enhancements

- Restaurant and menu management.
- Rider registration and assignment.
- Real-time rider location tracking.
- Order status updates.
- Payment gateway integration.
- Frontend and backend integration.
- Automated unit and integration testing.
- Public backend deployment.

## 👨‍💻 Developer

**Developed as a Java Spring Boot backend project.**

Technologies: Java | Spring Boot | PostgreSQL | Redis | RabbitMQ | React | Docker