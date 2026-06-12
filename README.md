# 🚀 Quiz App Microservices

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Microservices](https://img.shields.io/badge/Architecture-Microservices-red)

A Quiz Application built using **Spring Boot Microservices Architecture** with **Eureka Service Discovery**, **Spring Cloud Gateway**, **OpenFeign**, **Spring Data JPA**, and **PostgreSQL**.

This project demonstrates service discovery, API gateway routing, inter-service communication, load balancing, and database integration in a real-world microservices environment.

---

## ✨ Features

* Microservices Architecture
* Eureka Service Discovery
* Spring Cloud Gateway
* OpenFeign Client Communication
* PostgreSQL Integration
* Spring Data JPA & Hibernate
* Multiple Service Instances
* Client-Side Load Balancing
* RESTful APIs
* Scalable and Modular Design

---

## 🏗️ Architecture

The system consists of:

* Eureka Server (Service Registry)
* API Gateway (Single Entry Point)
* Quiz Service
* Two Instances of Question Service
* PostgreSQL Databases

The Question Service runs on **two instances (8080 & 8090)** to demonstrate load balancing through Eureka Service Discovery.

![Architecture Diagram](screenshots/Architecture.png)

---

## 📂 Project Structure

```text
quiz-app-microservices
│
├── api-gateway
│
├── question-service
│
├── quiz-service
│
├── service-registry
│
├── screenshots
│   ├── Architecture.png
│   ├── DB.png
│   ├── Eureka.png
│   └── Postman.png
│
├── .gitignore
│
└── README.md
```

---

## 🛠️ Tech Stack

| Technology           | Usage                 |
| -------------------- | --------------------- |
| Java 21              | Programming Language  |
| Spring Boot          | Backend Framework     |
| Spring Cloud Gateway | API Gateway           |
| Eureka Server        | Service Discovery     |
| OpenFeign            | Service Communication |
| Spring Data JPA      | ORM                   |
| Hibernate            | Persistence           |
| PostgreSQL           | Database              |
| Maven                | Build Tool            |
| Lombok               | Boilerplate Reduction |

---

## 🔧 Services & Ports

| Service                      | Port |
| ---------------------------- | ---- |
| Eureka Server                | 8761 |
| API Gateway                  | 8765 |
| Question Service Instance #1 | 8080 |
| Question Service Instance #2 | 8090 |
| Quiz Service                 | 8081 |

---

## 🗄️ Database Setup

Create the following PostgreSQL databases:

```sql
CREATE DATABASE question_service;
CREATE DATABASE quiz_service;
```

Update your PostgreSQL credentials inside:

```text
question-service/src/main/resources/application.properties

quiz-service/src/main/resources/application.properties
```

---

## ▶️ Running the Application

### 1️⃣ Start Eureka Server

```bash
cd service-registry
mvn spring-boot:run
```

Open:

```text
http://localhost:8761
```

---

### 2️⃣ Start API Gateway

```bash
cd api-gateway
mvn spring-boot:run
```

Gateway URL:

```text
http://localhost:8765
```

---

### 3️⃣ Start Question Service (Instance 1)

```bash
cd question-service
mvn spring-boot:run
```

Runs on:

```text
http://localhost:8080
```

---

### 4️⃣ Start Question Service (Instance 2)

```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=8090
```

Runs on:

```text
http://localhost:8090
```

---

### 5️⃣ Start Quiz Service

```bash
cd quiz-service
mvn spring-boot:run
```

Runs on:

```text
http://localhost:8081
```

---

## 🎯 Demo Flow

1. Client sends request to API Gateway (**8765**)
2. API Gateway discovers services through Eureka (**8761**)
3. Request is routed to Quiz Service (**8081**)
4. Quiz Service communicates with Question Service using OpenFeign
5. Question Service fetches data from PostgreSQL
6. Response is returned through API Gateway

---

## 🔗 API Endpoints

### Question Service

#### Get All Questions

```http
GET /question/allQuestions
```

#### Add Question

```http
POST /question/add
```

#### Generate Questions

```http
GET /question/generate?categoryName={category}&numQuestions={count}
```

#### Get Questions By IDs

```http
POST /question/getQuestions
```

#### Calculate Score

```http
POST /question/getScore
```

---

### Quiz Service

#### Create Quiz

```http
POST /quiz/create
```

#### Get Quiz Questions

```http
POST /quiz/get/{id}
```

#### Submit Quiz

```http
POST /quiz/submit/{id}
```

---

## 📦 Sample Request

### Create Quiz

```json
{
  "categoryName": "Java",
  "numQuestions": 5,
  "title": "Java Quiz"
}
```

---

## 📸 Screenshots

### Eureka Service Registry

![Eureka Dashboard](screenshots/Eureka.png)

---

### API Testing using Postman

![Postman Testing](screenshots/Postman.png)

---

### PostgreSQL Database

![Database](screenshots/DB.png)

---

## 🚀 Future Improvements

* Spring Security + JWT Authentication
* Docker & Docker Compose
* Kubernetes Deployment
* Resilience4j Circuit Breaker
* Distributed Tracing
* Prometheus & Grafana Monitoring
* CI/CD Pipeline using GitHub Actions

---

## 👨‍💻 Author

### Om Shankhpal

**Java Backend Developer | Spring Boot Enthusiast**

Built for learning and demonstrating:

* Spring Boot Microservices
* Service Discovery with Eureka
* API Gateway Routing
* OpenFeign Communication
* Load Balancing
* PostgreSQL Integration

---

## ⭐ Support

If you found this project useful, consider giving it a star ⭐ and feel free to fork it for learning purposes.

---

## 📜 License

This project is licensed under the MIT License.
