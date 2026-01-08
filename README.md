# Microservices Project

This repository contains a complete microservices architecture with the following services:

## 📦 Services

### 1. Config Server (Port 9090)
- Spring Cloud Config Server
- Centralized configuration management
- GitHub integration for configuration files

### 2. Service Discovery (Port 8761)
- Eureka Server
- Service registration and discovery
- Health monitoring

### 3. User Service (Port 8081)
- PostgreSQL database
- User management with roles
- 23 REST API endpoints
- Global exception handling
- Comprehensive logging

### 4. Hotel Service (Port 8082)
- MongoDB database
- Hotel search and filtering
- 28 REST API endpoints
- Advanced queries
- Service discovery integration

### 5. Rating Service (Port 8083)
- MySQL database
- Service-agnostic rating system
- 24 REST API endpoints
- Statistics and aggregation
- Helpful counter for reviews

---

## 🏗️ Architecture

```
API Gateway/Client
        ↓
    ┌───┴───┬───────┬───────┐
    ↓       ↓       ↓       ↓
User-Svc Hotel-Svc Rating-Svc (Services)
    ↓       ↓       ↓
  PgSQL  MongoDB  MySQL (Databases)
    
    ↑       ↑       ↑
    └───┬───┴───────┴───────┐
        ↓                   ↓
    Service Discovery    Config Server
    (Eureka - 8761)      (Port 9090)
```

---

## 🚀 Getting Started

### Prerequisites
- Java 21
- Maven 3.8+
- PostgreSQL (for User Service)
- MongoDB (for Hotel Service)
- MySQL (for Rating Service)
- Git

### Quick Start

1. **Clone Repository**
   ```bash
   git clone https://github.com/satyamaarav/microservices.git
   cd microservices
   ```

2. **Start Core Services**
   ```bash
   # Terminal 1: Config Server
   cd Config-Server
   mvnw spring-boot:run
   
   # Terminal 2: Service Discovery
   cd Service-Discovery
   mvnw spring-boot:run
   ```

3. **Start Business Services**
   ```bash
   # Terminal 3: User Service
   cd User-Service
   mvnw spring-boot:run
   
   # Terminal 4: Hotel Service
   cd Hotel-Service
   mvnw spring-boot:run
   
   # Terminal 5: Rating Service
   cd Rating-Service
   mvnw spring-boot:run
   ```

4. **Verify Services**
   - Config Server: http://localhost:9090/
   - Eureka Dashboard: http://localhost:8761/
   - User Service Health: http://localhost:8081/actuator/health
   - Hotel Service Health: http://localhost:8082/actuator/health
   - Rating Service Health: http://localhost:8083/actuator/health

---

## 📋 Service Details

### User Service
- **Database**: PostgreSQL
- **Endpoints**: 23
- **Features**: User management, roles, authentication
- **Files**: 
  - Model: User.java
  - Repository: UserRepository.java
  - Service: UserServiceImpl.java
  - Controller: UserController.java

### Hotel Service
- **Database**: MongoDB
- **Endpoints**: 28
- **Features**: Hotel search, filtering, ratings
- **Files**:
  - Model: Hotel.java
  - Repository: HotelRepository.java
  - Service: HotelServiceImpl.java
  - Controller: HotelController.java

### Rating Service
- **Database**: MySQL
- **Endpoints**: 24
- **Features**: Service ratings, reviews, statistics
- **Files**:
  - Model: Rating.java
  - Repository: RatingRepository.java
  - Service: RatingServiceImpl.java
  - Controller: RatingController.java

---

## 🧪 Testing

Each service includes a Postman collection:

- **User Service**: `User-Service-API-Collection.postman_collection.json`
- **Hotel Service**: `Hotel-Service-API-Collection.postman_collection.json`
- **Rating Service**: `Rating-Service-API-Collection.postman_collection.json`

Import these in Postman to test all endpoints.

---

## 📚 Documentation

Each service includes comprehensive documentation:

- **Setup Guides**: Complete configuration and setup instructions
- **Quick References**: Common commands and quick start
- **API Documentation**: All endpoints explained
- **Postman Collections**: Ready-to-use API tests

---

## 🔐 Features

✅ Service Discovery with Eureka
✅ Centralized Configuration Management
✅ Global Exception Handling
✅ Comprehensive Logging
✅ Input Validation
✅ Database Integration (PostgreSQL, MongoDB, MySQL)
✅ RESTful API Design
✅ Health Monitoring
✅ Metrics and Monitoring
✅ Async Processing (Logging)

---

## 📊 Technology Stack

- **Framework**: Spring Boot 4.0.1
- **Java**: 21
- **Cloud**: Spring Cloud 2025.1.0
- **Databases**: PostgreSQL, MongoDB, MySQL
- **Build**: Maven
- **Container**: Docker ready

---

## 🎯 API Endpoints Overview

### User Service (23 endpoints)
- 1 CREATE
- 6 READ
- 5 UPDATE
- 3 DELETE
- 5 VALIDATE
- 3 EXISTS CHECK

### Hotel Service (28 endpoints)
- 1 CREATE
- 10 READ
- 5 UPDATE
- 3 DELETE
- 5 VALIDATE
- 3 EXISTS CHECK
- 1 HEALTH

### Rating Service (24 endpoints)
- 1 CREATE
- 12 READ
- 5 UPDATE
- 3 DELETE
- 3 VALIDATE
- 2 EXISTS CHECK
- 1 HEALTH

---

## 📝 Configuration Files

Each service includes:
- **application.yml** - Service configuration
- **logback-spring.xml** - Logging setup
- **pom.xml** - Maven dependencies
- **application-dev.yml** - Development profile
- **application-prod.yml** - Production profile

---

## 🔄 CI/CD Integration

The project is ready for:
- Docker containerization
- Kubernetes deployment
- Jenkins/GitHub Actions CI/CD
- Cloud deployment (AWS, GCP, Azure)

---

## 📞 Support & Troubleshooting

### Common Issues

**Port Already in Use**
```bash
# Find process using port
lsof -i :8081

# Kill process
kill -9 <PID>
```

**Database Connection Failed**
- Verify database is running
- Check credentials in application.yml
- Ensure database exists

**Service Not Registering with Eureka**
- Verify Eureka Server is running (8761)
- Check Eureka URL in application.yml
- Review service logs

---

## 📈 Project Status

✅ User Service: Production Ready
✅ Hotel Service: Production Ready
✅ Rating Service: Production Ready
✅ Config Server: Production Ready
✅ Service Discovery: Production Ready

---

## 🎓 Learning Resources

- Spring Boot Official Docs: https://spring.io/projects/spring-boot
- Spring Cloud Documentation: https://spring.io/projects/spring-cloud
- Microservices Pattern: https://microservices.io/
- Docker Documentation: https://docs.docker.com/

---

## 📄 License

This project is licensed under the MIT License - see LICENSE file for details.

---

## 👨‍💻 Contributors

- Sachi (satyamaarav@gmail.com)

---

## 🚀 Version

**Current Version**: 1.0.0
**Last Updated**: January 9, 2026


