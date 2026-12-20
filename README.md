# Student Course Management Microservices

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-Backend-6DB33F)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-Microservices-6DB33F)
![MySQL](https://img.shields.io/badge/MySQL-8-4479A1)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36)



A distributed backend application for managing students, courses, and enrollments using Java, Spring Boot, Spring Cloud, and Docker.

The project demonstrates practical microservices architecture, including service discovery, centralized configuration, API Gateway routing, inter-service communication, fault tolerance, distributed tracing, application monitoring, and containerization.

## Technology Stack

| Category | Technologies |
|---|---|
| Programming Language | Java 21 |
| Backend Framework | Spring Boot |
| Microservices | Spring Cloud |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8 |
| Service Discovery | Netflix Eureka |
| API Gateway | Spring Cloud Gateway |
| Centralized Configuration | Spring Cloud Config Server |
| Inter-Service Communication | OpenFeign |
| Fault Tolerance | Resilience4j |
| Monitoring | Spring Boot Actuator, Spring Boot Admin |
| Distributed Tracing | Micrometer Tracing, Zipkin |
| Containerization | Docker, Docker Compose |
| Build Tool | Maven |
| Version Control | Git, GitHub |
| API Testing | Postman |

## Key Features

- Independent Student, Course, and Enrollment microservices.
- RESTful APIs for managing business entities.
- Database-per-service architecture using MySQL.
- DTO-based request and response handling.
- Request validation and global exception handling.
- Duplicate record validation.
- Dynamic service discovery using Netflix Eureka.
- Centralized API routing through Spring Cloud Gateway.
- Synchronous inter-service communication using OpenFeign.
- Circuit breaker implementation using Resilience4j.
- Centralized configuration using a public GitHub repository.
- Application health monitoring using Spring Boot Admin.
- Distributed request tracing using Zipkin.
- Docker Compose orchestration of 11 containers.
- Persistent database storage using Docker volumes.
- Environment-based database credential management.

## System Architecture

```mermaid
flowchart TD
    Client[Client / Postman] --> Gateway[API Gateway :8080]

    Gateway --> Student[Student Service :8081]
    Gateway --> Course[Course Service :8082]
    Gateway --> Enrollment[Enrollment Service :8083]

    Enrollment -->|OpenFeign + Resilience4j| Student
    Enrollment -->|OpenFeign + Resilience4j| Course

    Student --> StudentDB[(Student MySQL)]
    Course --> CourseDB[(Course MySQL)]
    Enrollment --> EnrollmentDB[(Enrollment MySQL)]

    GitHub[GitHub Config Repository] --> Config[Config Server :8888]

    Config -.-> Student
    Config -.-> Course
    Config -.-> Enrollment
    Config -.-> Gateway
    Config -.-> Admin[Admin Server :9090]

    Eureka[Eureka Server :8761]

    Student -.-> Eureka
    Course -.-> Eureka
    Enrollment -.-> Eureka
    Gateway -.-> Eureka
    Config -.-> Eureka
    Admin -.-> Eureka

    Admin -.->|Monitoring| Student
    Admin -.->|Monitoring| Course
    Admin -.->|Monitoring| Enrollment

    Gateway -.-> Zipkin[Zipkin :9411]
    Student -.-> Zipkin
    Course -.-> Zipkin
    Enrollment -.-> Zipkin
```

## Microservices and Infrastructure

| Service | Host Port | Responsibility |
|---|---:|---|
| API Gateway | 8080 | Central entry point and request routing |
| Student Service | 8081 | Student management |
| Course Service | 8082 | Course management |
| Enrollment Service | 8083 | Student-course enrollment management |
| Eureka Server | 8761 | Service registration and discovery |
| Config Server | 8888 | Centralized configuration management |
| Admin Server | 9090 | Application health monitoring |
| Zipkin | 9411 | Distributed tracing |
| Student MySQL | 3308 | Student database |
| Course MySQL | 3309 | Course database |
| Enrollment MySQL | 3310 | Enrollment database |

Each MySQL container uses port 3306 internally.

## Project Structure

```text
student-course-microservices/
├── student-service/
├── course-service/
├── enrollment-service/
├── eureka-server/
├── api-gateway/
├── config-server/
├── admin-server/
├── docs/
│   ├── architecture/
│   ├── api/
│   └── screenshots/
├── postman/
├── scripts/
├── .env.example
├── .gitignore
├── docker-compose.yml
└── README.md
```

## Database Architecture

The application follows the database-per-service pattern.

| Microservice | Database | Database Container |
|---|---|---|
| Student Service | student_db | student-mysql |
| Course Service | course_db | course-mysql |
| Enrollment Service | enrollment_db | enrollment-mysql |

Enrollment Service communicates with Student Service and Course Service through REST APIs rather than directly accessing their databases.

Database records are persisted using Docker named volumes.

## Centralized Configuration

Spring Cloud Config Server retrieves application configuration from a separate GitHub repository.

Configuration repository:

https://github.com/ykugandhar/student-course-config-repository

The repository maintains common application properties, service-specific properties, and Docker profile configurations.

Database passwords are supplied through environment variables rather than hardcoded configuration values.

## Getting Started

### Prerequisites

- Java 21
- Maven
- Git
- Docker Desktop or Docker Engine
- Docker Compose
- Postman (optional)
- Internet connectivity for dependency downloads and GitHub configuration retrieval

### 1. Clone the repository

```bash
git clone https://github.com/ykugandhar/student-course-microservices.git
cd student-course-microservices
```

### 2. Configure environment variables

On Windows PowerShell:

```powershell
Copy-Item .env.example .env
notepad .env
```

Configure the following database password variables with your own values:

```properties
STUDENT_DB_PASSWORD=YOUR_STUDENT_DB_PASSWORD
COURSE_DB_PASSWORD=YOUR_COURSE_DB_PASSWORD
ENROLLMENT_DB_PASSWORD=YOUR_ENROLLMENT_DB_PASSWORD
```

The `.env` file must not be committed to GitHub.

### 3. Build the Docker images

For a fresh installation, build the seven application images from their respective Dockerfiles.

```powershell
$services = @(
    "eureka-server",
    "config-server",
    "student-service",
    "course-service",
    "enrollment-service",
    "api-gateway",
    "admin-server"
)

foreach ($service in $services) {
    docker build -t "${service}:1.0" "./$service"

    if ($LASTEXITCODE -ne 0) {
        throw "Docker build failed for $service"
    }
}
```

Skip this step if all seven application images are already available locally.

### 4. Create Docker network and volumes

```powershell
docker network create sms-network

docker volume create student-mysql-data
docker volume create course-mysql-data
docker volume create enrollment-mysql-data
```

If the network or volumes already exist, reuse them.

### 5. Validate Docker Compose

```bash
docker compose config --quiet
```

### 6. Start the application

```bash
docker compose up -d
```

### 7. Verify container status

```bash
docker compose ps -a
```

The complete application consists of 11 containers.

### 8. Stop the application

```bash
docker compose stop
```

To restart existing containers:

```bash
docker compose start
```

To remove the application containers:

```bash
docker compose down
```

The external database volumes are retained.

## REST API Endpoints

All business APIs can be accessed through the API Gateway.

Base URL:

```text
http://localhost:8080
```

### Student Service

| Method | Endpoint | Description |
|---|---|---|
| GET | /student | Retrieve all students |
| GET | /student/{id} | Retrieve a student by ID |

### Course Service

| Method | Endpoint | Description |
|---|---|---|
| GET | /courses | Retrieve all courses |
| GET | /courses/{id} | Retrieve a course by ID |

### Enrollment Service

| Method | Endpoint | Description |
|---|---|---|
| GET | /enrollment | Retrieve all enrollments |
| GET | /enrollment/{id} | Retrieve complete enrollment details |

The enrollment response includes student and course information retrieved through inter-service communication.

Additional CRUD endpoint documentation will be maintained in the API documentation directory.

## Monitoring and Observability

### Eureka Dashboard

```text
http://localhost:8761
```

Provides service registration and discovery information.

### Spring Boot Admin Dashboard

```text
http://localhost:9090
```

Provides centralized application monitoring and health information.

### Zipkin Dashboard

```text
http://localhost:9411
```

Provides distributed request tracing across microservices.

### Config Server

```text
http://localhost:8888/student-service/docker/main
```

Returns centralized Student Service configuration for the Docker profile.

### Config Server Health

```text
http://localhost:8888/actuator/health
```

## Fault Tolerance

Resilience4j circuit breakers are implemented around downstream service calls from Enrollment Service.

The implementation helps handle unavailable downstream services and prevents repeated calls to failing services when the circuit breaker is open.

## Docker Deployment

The application uses:

- Seven custom Spring Boot Docker images.
- Three MySQL containers.
- One Zipkin container.
- A shared Docker bridge network.
- Three persistent database volumes.
- Environment-based runtime configuration.

The complete system has been tested locally with all 11 containers reporting healthy status.

## Project Screenshots

### Docker Compose Deployment

All 11 application and infrastructure containers.

![Docker Containers](docs/screenshots/docker-containers.png)

### Eureka Service Discovery

Centralized service registration and discovery.

![Eureka Dashboard](docs/screenshots/eureka-dashboard.png)

### Spring Boot Admin Monitoring

Centralized application health monitoring.

![Admin Dashboard](docs/screenshots/admin-dashboard.png)

### Zipkin Distributed Tracing

Distributed request monitoring across microservices.

![Zipkin Dashboard](docs/screenshots/zipkin-dashboard.png)

### Inter-Service Communication

Enrollment Service communicating with Student and Course
Services through OpenFeign.

![Distributed Tracing](docs/screenshots/distributed-tracing.png)

### Student Service API

![Student API](docs/screenshots/student-api.png)

### Course Service API

![Course API](docs/screenshots/course-api.png)

### Enrollment Service API

![Enrollment API](docs/screenshots/enrollment-api.png)

### Centralized Configuration

Spring Cloud Config Server retrieving configuration
from the GitHub configuration repository.

![Config Server](docs/screenshots/config-server.png)


## Future Enhancements

- Spring Security and JWT authentication.
- Role-based authorization.
- JUnit and Mockito automated testing.
- Apache Kafka event-driven communication.
- GitHub Container Registry integration.
- GitHub Actions CI/CD pipelines.
- Cloud deployment.
- Gateway route restrictions and production security hardening.
- Centralized logging and container optimization.

## Project Status

The core microservices architecture, Docker Compose deployment, and GitHub-backed centralized configuration are implemented and tested locally.

This project is intended for learning and portfolio demonstration. Additional security, automated testing, and production hardening are required before unrestricted public deployment.

## Author

**Kornu Yugandhar**

Java Backend Developer

GitHub: https://github.com/ykugandhar







