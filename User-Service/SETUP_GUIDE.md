# User Service - Setup & Running Guide

## Prerequisites
- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12+
- Git

---

## Step 1: PostgreSQL Setup

### 1.1 Create Database
```sql
CREATE DATABASE userservice_db;
```

### 1.2 Create User (if not exists)
```sql
CREATE USER postgres WITH PASSWORD 'postgres';
ALTER ROLE postgres WITH SUPERUSER;
```

### 1.3 Grant Privileges
```sql
GRANT ALL PRIVILEGES ON DATABASE userservice_db TO postgres;
```

---

## Step 2: Application Configuration

The application is already configured in `application.yml` with:
- PostgreSQL datasource on `localhost:5432`
- Database name: `userservice_db`
- Username: `postgres`
- Password: `postgres`
- Server port: `8081`

---

## Step 3: Building the Application

### From Command Line:
```bash
cd C:\Users\sachi\OneDrive\Desktop\Microservices\User-Service
mvn clean install
```

### Using Maven Wrapper (Windows):
```bash
mvnw.cmd clean install
```

---

## Step 4: Running the Application

### Option 1: Using Maven
```bash
mvn spring-boot:run
```

### Option 2: Using Java
```bash
java -jar target/User-Service-0.0.1-SNAPSHOT.jar
```

### Option 3: Using Maven Wrapper
```bash
mvnw.cmd spring-boot:run
```

---

## Step 5: Verify Application is Running

1. Check if service is up:
   ```bash
   curl http://localhost:8081/actuator/health
   ```

2. Expected response:
   ```json
   {
     "status": "UP"
   }
   ```

3. Try creating a user:
   ```bash
   curl -X POST http://localhost:8081/api/users \
     -H "Content-Type: application/json" \
     -d '{
       "name": "Test User",
       "email": "test@example.com",
       "password": "password123",
       "phone": 9876543210,
       "role": "USER"
     }'
   ```

---

## Project Structure

```
User-Service/
├── src/
│   ├── main/
│   │   ├── java/com/user/service/
│   │   │   ├── UserServiceApplication.java (Main entry point)
│   │   │   ├── controller/
│   │   │   │   └── UserController.java (REST endpoints)
│   │   │   ├── service/
│   │   │   │   └── UserServiceImpl.java (Business logic)
│   │   │   ├── repository/
│   │   │   │   └── UserRepo.java (Data access layer)
│   │   │   └── model/
│   │   │       └── User.java (Entity model)
│   │   └── resources/
│   │       ├── application.yml (Configuration)
│   │       └── application.properties
│   └── test/
│       └── java/com/user/service/
│           └── UserServiceApplicationTests.java
├── pom.xml (Maven configuration)
├── API_DOCUMENTATION.md (Complete API docs)
└── SETUP_GUIDE.md (This file)
```

---

## API Endpoints Summary

### Base URL: `http://localhost:8081/api/users`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/` | Create new user |
| GET | `/` | Get all users |
| GET | `/{id}` | Get user by ID |
| GET | `/email/{email}` | Get user by email |
| GET | `/phone/{phone}` | Get user by phone |
| PUT | `/{id}` | Update entire user |
| PATCH | `/{id}/email` | Update user email |
| PATCH | `/{id}/phone` | Update user phone |
| PATCH | `/{id}/password` | Update user password |
| PATCH | `/{id}/role` | Update user role |
| DELETE | `/{id}` | Delete user by ID |
| DELETE | `/email/{email}` | Delete user by email |
| DELETE | `/` | Delete all users |
| GET | `/role/{role}` | Get users by role |
| GET | `/exists/id/{id}` | Check if user exists (by ID) |
| GET | `/exists/email/{email}` | Check if user exists (by email) |
| GET | `/exists/phone/{phone}` | Check if user exists (by phone) |
| GET | `/count` | Get total user count |
| POST | `/validate/email` | Validate email format |
| POST | `/validate/password` | Validate password strength |
| POST | `/validate/phone` | Validate phone format |

---

## Features Implemented

### ✅ CRUD Operations
- **Create:** POST `/` - Create new user with validation
- **Read:** GET endpoints for single/multiple users
- **Update:** PUT and PATCH endpoints for various update scenarios
- **Delete:** DELETE endpoints for removing users

### ✅ Search & Filter
- Find users by ID, Email, Phone, or Role
- Check user existence without throwing exceptions
- Get total user count

### ✅ Validation
- Email format validation (RFC compliant)
- Password validation (minimum 6 characters)
- Phone validation (exactly 10 digits)
- Database constraint validation (unique email & phone)

### ✅ Error Handling
- Custom error messages
- Appropriate HTTP status codes
- Logging for all operations

### ✅ Database
- PostgreSQL integration
- Hibernate ORM
- Automatic schema creation/updates
- Transaction support

---

## Troubleshooting

### 1. PostgreSQL Connection Error
**Error:** `org.postgresql.util.PSQLException: Connection refused`

**Solution:**
- Ensure PostgreSQL is running
- Check database credentials in `application.yml`
- Verify database `userservice_db` exists

### 2. Table Not Created
**Error:** `PSQLException: ERROR: relation "user" does not exist`

**Solution:**
- Hibernation is set to `ddl-auto: update`
- Tables will be created on first run
- Check PostgreSQL logs for creation errors

### 3. Port Already in Use
**Error:** `Address already in use: 8081`

**Solution:**
- Change port in `application.yml`: `server.port: 8082`
- Or kill process using port 8081

### 4. Unique Constraint Violation
**Error:** `duplicate key value violates unique constraint`

**Solution:**
- Email and Phone must be unique
- Check if user with same email/phone already exists

---

## Dependencies

The application uses:
- **Spring Boot 4.0.1** - Framework
- **Spring Cloud 2025.1.0** - Microservices support
- **Spring Data JPA** - Database access
- **PostgreSQL Driver** - Database connectivity
- **Lombok** - Code generation
- **Jakarta Validation** - Input validation
- **Spring Cloud Config Client** - Configuration management
- **Eureka Client** - Service discovery

---

## Development Tips

### 1. Testing Endpoints
Use **Postman** or **cURL** for testing:
```bash
# Example: Create user with cURL
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John","email":"john@example.com","password":"pass123","phone":9999999999,"role":"USER"}'
```

### 2. Viewing Logs
Check console for detailed logs on each operation.

### 3. Database Inspection
Connect to PostgreSQL and query:
```sql
SELECT * FROM "user";
```

### 4. Modifying Validation Rules
Edit `UserServiceImpl.java`:
- `EMAIL_REGEX` - For email pattern
- `validateUserPassword()` - Password requirements
- `validateUserPhone()` - Phone number format

---

## Next Steps

1. ✅ Complete PostgreSQL configuration
2. ✅ Implement UserService with all methods
3. ✅ Create comprehensive UserController
4. 🔄 **Next:** Configure other microservices (Config-Server, Service-Discovery)
5. 🔄 **Next:** Add authentication & authorization
6. 🔄 **Next:** Implement error handling middleware
7. 🔄 **Next:** Add API documentation (Swagger/OpenAPI)

---

## Support

For issues or questions:
1. Check API_DOCUMENTATION.md for endpoint details
2. Review error messages in application logs
3. Verify PostgreSQL is running and accessible
4. Check all dependencies are properly installed

---

## Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Lombok Documentation](https://projectlombok.org/)


