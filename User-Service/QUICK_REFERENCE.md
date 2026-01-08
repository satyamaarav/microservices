# User Service - Quick Reference Guide

## 🚀 Quick Start

### 1. Start PostgreSQL
```bash
# Windows
psql -U postgres

# Create database
CREATE DATABASE userservice_db;
```

### 2. Build Application
```bash
cd User-Service
mvnw.cmd clean install
```

### 3. Run Application
```bash
mvnw.cmd spring-boot:run
```

### 4. Verify Running
```bash
curl http://localhost:8081/actuator/health
```

---

## 📋 Most Common Operations

### Create User
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "password123",
    "phone": 9876543210,
    "role": "USER"
  }'
```

### Get All Users
```bash
curl http://localhost:8081/api/users
```

### Get User by ID
```bash
curl http://localhost:8081/api/users/1
```

### Update User Email
```bash
curl -X PATCH "http://localhost:8081/api/users/1/email?email=newemail@example.com"
```

### Delete User
```bash
curl -X DELETE http://localhost:8081/api/users/1
```

### Get Users by Role
```bash
curl http://localhost:8081/api/users/role/ADMIN
```

### Check User Exists
```bash
curl http://localhost:8081/api/users/exists/email/john@example.com
```

### Validate Email
```bash
curl -X POST "http://localhost:8081/api/users/validate/email?email=john@example.com"
```

---

## 🔧 Configuration

### application.yml
```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/userservice_db
    username: postgres
    password: postgres
  jpa:
    hibernate:
      ddl-auto: update

server:
  port: 8081
```

---

## 📁 File Locations

| File | Location |
|------|----------|
| Interface | `src/main/java/.../service/impl/UserService.java` |
| Implementation | `src/main/java/.../service/UserServiceImpl.java` |
| Controller | `src/main/java/.../controller/UserController.java` |
| Repository | `src/main/java/.../repository/UserRepo.java` |
| Entity | `src/main/java/.../model/User.java` |
| Config | `src/main/resources/application.yml` |

---

## ✅ Validation Rules

| Field | Rules |
|-------|-------|
| **Email** | Valid format, Unique, Not null |
| **Password** | Min 6 chars, Not null |
| **Phone** | 10 digits, Unique, Positive |
| **Name** | Min 2 chars, Not null |
| **Role** | Optional |

---

## 🔗 All Endpoints (23 Total)

### CRUD (9 endpoints)
```
POST   /api/users                          - Create
GET    /api/users                          - Get all
GET    /api/users/{id}                     - Get by ID
PUT    /api/users/{id}                     - Update full
PATCH  /api/users/{id}/email               - Update email
PATCH  /api/users/{id}/phone               - Update phone
PATCH  /api/users/{id}/password            - Update password
PATCH  /api/users/{id}/role                - Update role
DELETE /api/users/{id}                     - Delete
```

### Search & Filter (5 endpoints)
```
GET    /api/users/{id}                     - Get by ID
GET    /api/users/email/{email}            - Get by email
GET    /api/users/phone/{phone}            - Get by phone
GET    /api/users/role/{role}              - Get by role
GET    /api/users/count                    - Get count
```

### Check Existence (3 endpoints)
```
GET    /api/users/exists/id/{id}           - Exists by ID?
GET    /api/users/exists/email/{email}     - Exists by email?
GET    /api/users/exists/phone/{phone}     - Exists by phone?
```

### Validation (3 endpoints)
```
POST   /api/users/validate/email           - Validate email
POST   /api/users/validate/password        - Validate password
POST   /api/users/validate/phone           - Validate phone
```

### Delete (3 endpoints)
```
DELETE /api/users/{id}                     - Delete by ID
DELETE /api/users/email/{email}            - Delete by email
DELETE /api/users                          - Delete all
```

---

## 📊 Service Methods (22 Total)

### Create (1)
- `createUser(User)` → User

### Read (5)
- `getUserById(long)` → User
- `getUserByIdOptional(long)` → Optional<User>
- `getUserByEmail(String)` → User
- `getUserByPhone(long)` → User
- `getAllUsers()` → List<User>

### Update (5)
- `updateUser(long, User)` → User
- `updateUserEmail(long, String)` → User
- `updateUserPhone(long, long)` → User
- `updateUserPassword(long, String)` → User
- `updateUserRole(long, String)` → User

### Delete (3)
- `deleteUserById(long)` → boolean
- `deleteUserByEmail(String)` → boolean
- `deleteAllUsers()` → void

### Search & Filter (5)
- `getUsersByRole(String)` → List<User>
- `userExistsById(long)` → boolean
- `userExistsByEmail(String)` → boolean
- `userExistsByPhone(long)` → boolean
- `getTotalUserCount()` → long

### Validation (3)
- `validateUserEmail(String)` → boolean
- `validateUserPassword(String)` → boolean
- `validateUserPhone(long)` → boolean

---

## 🗄️ Database

### Connection
```
Host: localhost
Port: 5432
Database: userservice_db
Username: postgres
Password: postgres
```

### Table: user
```sql
id          BIGSERIAL PRIMARY KEY
name        VARCHAR(255) NOT NULL
email       VARCHAR(255) NOT NULL UNIQUE
password    VARCHAR(255) NOT NULL
phone       BIGINT NOT NULL UNIQUE
role        VARCHAR(255)
```

---

## 📝 Response Format

### Success (200/201)
```json
{
  "success": true,
  "message": "Operation successful",
  "data": { ... },
  "timestamp": 1705000000000
}
```

### Error (400/404/500)
```json
{
  "success": false,
  "message": "Error description",
  "data": null,
  "timestamp": 1705000000000
}
```

---

## 🐛 Troubleshooting

| Issue | Solution |
|-------|----------|
| Connection refused | Start PostgreSQL |
| Table not found | Run application once (Hibernate auto-creates) |
| Port in use | Change port in application.yml |
| Email duplicate | Email must be unique |
| Phone duplicate | Phone must be unique |
| Validation failed | Check field requirements |

---

## 📚 Documentation Files

- **API_DOCUMENTATION.md** - Complete API reference
- **SETUP_GUIDE.md** - Detailed setup instructions
- **IMPLEMENTATION_SUMMARY.md** - Implementation overview
- **QUICK_REFERENCE.md** - This file

---

## 🚀 Performance Tips

1. **Batch Operations:** Batch size set to 20
2. **Fetch Size:** Fetch size set to 50
3. **Read-Only Queries:** Use readOnly = true for queries
4. **Transactions:** All writes in transactions
5. **Indexing:** ID (PK), Email (unique), Phone (unique)

---

## 🔐 Security Notes

- ⚠️ Store passwords encrypted in production
- ⚠️ Add Spring Security authentication
- ⚠️ Use HTTPS instead of HTTP
- ⚠️ Implement rate limiting
- ⚠️ Add request validation
- ⚠️ Sanitize inputs

---

## 📦 Dependencies

- **Spring Boot 4.0.1**
- **Spring Cloud 2025.1.0**
- **Spring Data JPA**
- **PostgreSQL Driver**
- **Lombok**
- **Jakarta Validation**

---

## 🎯 Testing Checklist

- [ ] Create user with valid data
- [ ] Create user with duplicate email (should fail)
- [ ] Get all users
- [ ] Get user by ID
- [ ] Update user email
- [ ] Update user password
- [ ] Delete user by ID
- [ ] Get users by role
- [ ] Check user exists
- [ ] Validate email format
- [ ] Total user count

---

## 📊 Statistics

| Metric | Count |
|--------|-------|
| Service Methods | 22 |
| REST Endpoints | 23 |
| Validation Rules | 3 |
| Database Tables | 1 |
| Unique Constraints | 2 |
| Documentation Files | 4 |

---

## 🎓 Learning Resources

- [Spring Boot Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [PostgreSQL Docs](https://www.postgresql.org/docs/)
- [REST API Best Practices](https://restfulapi.net/)
- [Lombok Guide](https://projectlombok.org/)

---

**Last Updated:** January 9, 2026
**Version:** 1.0.0
**Status:** ✅ Complete and Ready


