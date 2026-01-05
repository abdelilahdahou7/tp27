# TP 26: Microservices Resilience & Containerization

This project demonstrates the implementation of resilience patterns in a Microservices architecture using **Spring Boot**, **Resilience4j**, and **Docker**. It consists of two services: `book-service` and `pricing-service`.

## 🏗 Architecture

- **Pricing Service** (`:8081` / `:8085` exposed): A simple service that returns price details for a given book ID.
- **Book Service** (`:8080`): Fetches book details from a database and consumes `pricing-service` to get the price.
    - Uses **Resilience4j Circuit Breaker** to handle failures when `pricing-service` is down.
    - configured with **OpenFeign** or **RestTemplate** (Code uses RestTemplate).
- **MySQL**: Persistent storage for `book-service`.
- **Docker Compose**: Orchestrates the stack with instances of book-service and healthy dependencies.

## 🛠 Technology Stack

- **Java 17**
- **Spring Boot 3.x**
- **Spring Cloud Circuit Breaker (Resilience4j)**
- **Spring Data JPA / MySQL**
- **Docker & Docker Compose**

## 🚀 Getting Started

### Prerequisites
- Docker & Docker Compose

### Running the Stack
1. Clone the repository:
   ```bash
   git clone https://github.com/abdelilahdahou7/tp26.git
   cd tp26
   ```

2. Build and run with Docker Compose:
   ```bash
   docker-compose up --build -d
   ```

3. Check Services:
   - **Pricing Service**: http://localhost:8085/prices/1
   - **Book Service**: http://localhost:8080/books/1

### Testing Resilience
1. Stop the pricing service:
   ```bash
   docker-compose stop pricing-service
   ```
2. Call the Book Service again:
   - You should see a fallback response (e.g., price `-1` or default value) instead of an internal server error.
   - This demonstrates the Circuit Breaker is open or handling the failure.

## 📂 Project Structure

```
tp26/
├── book-service/       # Spring Boot Application (JPA, Web, Resilience4j)
├── pricing-service/    # Spring Boot Application (Web, Actuator)
├── docker-compose.yml  # Stack definition
└── README.md           # This file
```

## 📝 Configuration Highlights

**Circuit Breaker (Book Service):**
```yaml
resilience4j:
  circuitbreaker:
    instances:
      pricing:
        slidingWindowSize: 10
        failureRateThreshold: 50
        waitDurationInOpenState: 5s
```

**Docker Compose Healthchecks:**
Ensures specific boot order so `book-service` only starts after `mysqldb` and `pricing-service` are healthy.

## 👤 Author
Abdelilah Dahou
