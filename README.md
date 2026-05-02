# 🔐 Secure Task Management API

A production-ready **Spring Boot backend application** implementing **JWT Authentication, Refresh Token with Redis, and Role-Based Access Control (RBAC)**.

---

## 🚀 Features

* 🔐 JWT-based Authentication (Access + Refresh Token)
* 🧠 Refresh Token stored in Redis (secure session handling)
* 🚪 Logout functionality (token invalidation)
* 🛡️ Role-Based Access Control (USER / ADMIN)
* 📋 Task Management (Create, Fetch, Delete)
* 🔑 Password encryption using BCrypt
* ⚡ Spring Security with custom JWT filter
* 🧩 Clean layered architecture (Controller → Service → Repository)

---

## 🧠 Architecture Overview

```
Client → JWT Token → Spring Security Filter → Controller → Service → Database
                     ↓
                 Redis (Refresh Token)
```

---

## 🛠️ Tech Stack

* Java 17+
* Spring Boot 3
* Spring Security
* Spring Data JPA
* MySQL
* Redis
* JWT (jjwt)
* Lombok

---

## 🔑 Authentication Flow

### 🔐 Login

* User logs in with email & password
* Returns:

    * Access Token (short-lived)
    * Refresh Token (stored in Redis)

---

### 🔁 Refresh Token Flow

* Client sends refresh token
* Server validates:

    * JWT signature
    * Expiry
    * Redis match
* New access token is generated

---

### 🚪 Logout

* Refresh token is deleted from Redis
* User session invalidated

---

## 🔐 Role-Based Access Control

| Role  | Access                 |
| ----- | ---------------------- |
| USER  | Task APIs              |
| ADMIN | Task APIs + Admin APIs |

---

## 📌 API Endpoints

### 🔐 Auth APIs

| Method | Endpoint       | Description          |
| ------ | -------------- | -------------------- |
| POST   | /auth/register | Register new user    |
| POST   | /auth/login    | Login & get tokens   |
| POST   | /auth/refresh  | Get new access token |
| POST   | /auth/logout   | Logout user          |

---

### 📋 Task APIs (Protected)

| Method | Endpoint    | Description    |
| ------ | ----------- | -------------- |
| POST   | /tasks      | Create task    |
| GET    | /tasks      | Get user tasks |
| DELETE | /tasks/{id} | Delete task    |

---

### 👑 Admin APIs

| Method | Endpoint    | Description         |
| ------ | ----------- | ------------------- |
| GET    | /admin/test | Admin-only endpoint |

---

## 🔐 Security Implementation

* JWT Filter for request validation
* Spring Security configuration for endpoint protection
* Method-level security using `@PreAuthorize`
* Redis-backed refresh token validation
* Ownership validation in service layer

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the repository

```
git clone https://github.com/your-username/secure-task-api.git
cd secure-task-api
```

---

### 2️⃣ Configure MySQL

Update `application.yml`:

```
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/secure_task
    username: root
    password: your_password
```

---

### 3️⃣ Start Redis

```
docker run -d -p 6379:6379 redis
```

---

### 4️⃣ Run the application

```
mvn spring-boot:run
```

---

## 🧪 Sample CURL

### Login

```
curl --location 'http://localhost:8081/auth/login' \
--header 'Content-Type: application/json' \
--data-raw '{
  "email": "user@gmail.com",
  "password": "123456"
}'
```

---

### Create Task

```
curl --location 'http://localhost:8081/tasks' \
--header 'Authorization: Bearer YOUR_TOKEN' \
--header 'Content-Type: application/json' \
--data '{
  "title": "Learn Spring Security",
  "description": "JWT + Redis"
}'
```

---

## 💡 Key Learnings

* Stateless authentication using JWT
* Secure token lifecycle management with Redis
* Role-based authorization in Spring Security
* Clean architecture and separation of concerns

---

## 📌 Future Improvements

* Pagination & sorting
* Global exception handling
* Swagger API documentation
* Dockerized deployment
* Unit & integration tests

---

## 👨‍💻 Author

Anshuman Dalabehera – Backend Developer (Spring Boot)

---

⭐ If you found this useful, give it a star!
