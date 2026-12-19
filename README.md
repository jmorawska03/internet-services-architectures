# Employee and Department Management System

A microservices-based application developed for the **Internet Service Architecture** course, focused on managing employees and departments. The project demonstrates a distributed system architecture using Spring Boot, Spring Cloud, an Angular frontend and containerization with Docker and Docker Compose.

## Project Overview

The application enables users to manage employees and departments, including their relationships, through a web-based interface.

The system follows a **microservices architecture**, separating business logic into independent services. It incorporates centralized configuration, service discovery, API routing and load balancing to support communication between services and improve scalability.

## Technologies

- **Backend:** Java 17, Spring Boot, Spring Data JPA.
- **Microservices:** Spring Cloud Gateway, Netflix Eureka, Spring Cloud Config Server, Spring Cloud LoadBalancer.
- **Database:** PostgreSQL, Flyway for database schema migrations.
- **Frontend:** Angular, TypeScript, HTML, CSS, NGINX.
- **Containerization:** Docker, Docker Compose.

## Key Features
- **Employee Management:** Supports creating, viewing, updating and deleting employees.
- **Department Management:** Supports creating, viewing, updating and deleting departments.
- **Employee–Department Relationships:** Enables assigning employees to departments and displaying their associated information.
- **Service Discovery:** Uses Netflix Eureka for dynamic service registration and discovery.
- **API Gateway:** Provides a unified entry point for routing requests to backend services.
- **Load Balancing:** Distributes requests between available service instances.
- **Containerization:** Enables deployment of the entire application infrastructure using Docker Compose.

## Project Structure

The system consists of independent microservices, an Angular frontend
and dedicated databases.

```text
internet-services-architectures/
├── gateway-service        # API Gateway (Spring Cloud Gateway)
├── discovery-service      # Service Discovery (Netflix Eureka)
├── configuration-service  # Centralized Configuration
├── department-service     # Department Management Microservice
├── employee-service       # Employee Management Microservice
├── frontend               # Angular application served by NGINX
└── docker-compose.yml     # Containerized infrastructure
```

## Setup and Execution

### 1. Build the application

Run the following command from the root directory:

```bash
./mvnw clean package -DskipTests
```

### 2. Start Docker containers

```bash
docker-compose up -d --build
```

Wait until all services have started and registered with the discovery service.

### 3. Access the application

- **Web Application:** http://localhost:4200
- **API Gateway:** http://localhost:8080
- **Eureka Dashboard:** http://localhost:8761

### 4. Stop the application

```bash
docker-compose down
```

To stop the application and remove database volumes:

```bash
docker-compose down -v
```