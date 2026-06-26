# 🚖 Uber Backend Clone

A scalable **Uber-like ride sharing backend** built using **Java, Spring Boot and Microservices**.

The application follows an event-driven microservices architecture where ride requests, driver matching and location tracking are handled by independent services communicating through Kafka.

---

# ✨ Features

- User ride request workflow
- Driver matching
- Real-time driver location updates
- Nearby driver search using Redis
- Event-driven communication using Kafka
- RESTful APIs
- Dockerized deployment
- API documentation using Swagger

---

# 🏗 Architecture

```
                Client
                   │
                   │
         ┌─────────▼─────────┐
         │   Ride Service    │
         └─────────┬─────────┘
                   │
          Ride Requested Event
                   │
                Kafka
                   │
         ┌─────────▼─────────┐
         │ Matching Service  │
         └─────────┬─────────┘
                   │
      Calls Location Service
                   │
         ┌─────────▼─────────┐
         │ Location Service  │
         └─────────┬─────────┘
                   │
                 Redis
```

---

# 🧩 Microservices

## Ride Service

Responsible for

- Creating ride requests
- Managing ride lifecycle
- Publishing ride events to Kafka

---

## Matching Service

Responsible for

- Consuming ride events
- Finding nearby drivers
- Communicating with Location Service using OpenFeign

---

## Location Service

Responsible for

- Updating driver locations
- Storing locations in Redis
- Finding nearby drivers

---

# ⚙ Tech Stack

### Backend

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Spring Validation
- OpenFeign

### Messaging

- Apache Kafka

### Database

- MySQL
- Redis

### DevOps

- Docker
- Docker Compose
- Maven

### Documentation

- Swagger / OpenAPI

---

# 🚀 Getting Started

## Clone the repository

```bash
git clone https://github.com/<your-username>/uber-backend-project.git
```

---

## Start Docker

```bash
docker-compose up -d
```

---

## Run Services

Start each service individually

- ride-service
- matching-service
- location-service

---

# 📖 API Documentation

Once the services are running

Ride Service

```
http://localhost:<ride-port>/swagger-ui/index.html
```

Matching Service

```
http://localhost:<matching-port>/swagger-ui/index.html
```

Location Service

```
http://localhost:<location-port>/swagger-ui/index.html
```

---

# 📂 Project Structure

```
uber-backend-project
│
├── ride-service
│
├── matching-service
│
├── location-service
│
├── docker-compose.yml
│
└── README.md
```

---

# 🔄 Request Flow

1. Client creates a ride request.

2. Ride Service publishes an event to Kafka.

3. Matching Service consumes the event.

4. Matching Service requests nearby drivers from Location Service.

5. Location Service searches Redis.

6. Matching Service returns the best available driver.

---

# Future Improvements

- Authentication using JWT
- API Gateway
- Service Discovery
- Distributed Tracing
- Circuit Breaker
- Notification Service

---

# Author

**Abhay Bhandari**

GitHub: https://github.com/Abhay-Bhandari
