# User Service - Architecture & Flow Diagrams

## System Architecture

```
┌──────────────────────────────────────────────────────────────────┐
│                        CLIENT LAYER                              │
│                   (Browser, Mobile, API)                         │
└────────────────────────┬─────────────────────────────────────────┘
                         │
                         │ HTTP Requests
                         ▼
┌──────────────────────────────────────────────────────────────────┐
│                     REST API LAYER                               │
│                    (UserController)                              │
│                                                                  │
│  • 23 REST Endpoints                                            │
│  • Request Routing                                              │
│  • Response Formatting                                          │
│  • Error Handling                                               │
└────────────────────────┬─────────────────────────────────────────┘
                         │
                         │ Method Calls
                         ▼
┌──────────────────────────────────────────────────────────────────┐
│                   SERVICE LAYER                                  │
│                  (UserServiceImpl)                                │
│                                                                  │
│  • CRUD Operations (5 methods)                                  │
│  • Business Logic (22 methods)                                  │
│  • Validation (3 methods)                                       │
│  • Search & Filter (5 methods)                                  │
│  • Transaction Management                                       │
│  • Logging                                                      │
└────────────────────────┬─────────────────────────────────────────┘
                         │
                         │ Data Access
                         ▼
┌──────────────────────────────────────────────────────────────────┐
│                 REPOSITORY LAYER                                 │
│                    (UserRepo)                                    │
│                                                                  │
│  • Extends JpaRepository                                        │
│  • CRUD Methods (inherited)                                     │
│  • Custom Queries                                               │
│  • Database Operations                                          │
└────────────────────────┬─────────────────────────────────────────┘
                         │
                         │ SQL Queries
                         ▼
┌──────────────────────────────────────────────────────────────────┐
│                  DATABASE LAYER                                  │
│                   (PostgreSQL)                                   │
│                                                                  │
│  • Host: localhost:5432                                         │
│  • Database: userservice_db                                     │
│  • Table: user                                                  │
│  • ACID Compliance                                              │
│  • Transaction Support                                          │
└──────────────────────────────────────────────────────────────────┘
```

---

## Request Flow Diagram

```
┌─────────────┐
│   Client    │
└──────┬──────┘
       │
       │ 1. HTTP POST /api/users
       │    {name, email, password, phone, role}
       │
       ▼
┌──────────────────────────────────────────┐
│      UserController.createUser()         │
│                                          │
│  • Receives JSON request body            │
│  • Deserializes to User object           │
│  • Logs request                          │
│  • Calls service layer                   │
└──────────────────────┬───────────────────┘
                       │
                       │ 2. userService.createUser(user)
                       │
                       ▼
┌──────────────────────────────────────────────────────┐
│      UserServiceImpl.createUser(User)                 │
│                                                      │
│  ✓ Logs operation                                   │
│  ✓ Check if email exists → throws exception         │
│  ✓ Check if phone exists → throws exception         │
│  ✓ Validate email format → throws exception         │
│  ✓ Validate password strength → throws exception    │
│  ✓ Validate phone format → throws exception         │
│  ✓ Pass to repository                               │
└──────────────────────┬───────────────────────────────┘
                       │
                       │ 3. userRepo.save(user)
                       │
                       ▼
┌──────────────────────────────────────────┐
│        JPA Repository Layer              │
│                                          │
│  • Generates SQL INSERT statement        │
│  • Executes on database                  │
│  • Returns saved User object with ID     │
└──────────────────────┬───────────────────┘
                       │
                       │ 4. SQL INSERT
                       │
                       ▼
┌──────────────────────────────────────────┐
│        PostgreSQL Database               │
│                                          │
│  INSERT INTO user(...) VALUES(...)       │
│  RETURNING id, name, email, password...  │
└──────────────────────┬───────────────────┘
                       │
                       │ 5. User saved with ID
                       │
                       ▼
┌──────────────────────────────────────────────┐
│     Service returns User to Controller       │
│                                              │
│  userRepo.save() returns User object         │
│  Propagates back through service layer       │
└──────────────────────┬──────────────────────┘
                       │
                       │ 6. Format response
                       │
                       ▼
┌────────────────────────────────────────────────────┐
│  UserController builds response                    │
│                                                    │
│  {                                                 │
│    "success": true,                               │
│    "message": "User created successfully",        │
│    "data": {User object},                         │
│    "timestamp": 1705000000000                     │
│  }                                                │
└────────────────────────┬──────────────────────────┘
                         │
                         │ 7. HTTP 201 Created
                         │
                         ▼
┌─────────────────────┐
│   Response to       │
│   Client (JSON)     │
└─────────────────────┘
```

---

## CRUD Operations Flow

```
CREATE              READ                UPDATE              DELETE
────────           ──────               ──────              ──────

POST /users    GET /users/{id}    PUT /users/{id}    DELETE /users/{id}
      │               │                   │                    │
      │               │                   │                    │
      ▼               ▼                   ▼                    ▼

Validate        Check Exists        Check Exists        Check Exists
Input Data      & Fetch             & Fetch            & Fetch
      │               │                   │                    │
      │               │                   │                    │
      ▼               ▼                   ▼                    ▼

Check Duplicates   Return User      Validate New      Remove from
(Email/Phone)                       Data              Database
      │               │                   │                    │
      │               │                   │                    │
      ▼               ▼                   ▼                    ▼

Save to DB      Return 200 OK     Update in DB       Return Success
      │               │                   │                    │
      │               │                   │                    │
      ▼               ▼                   ▼                    ▼

Return 201    +─────────────+    +──────────────+    ┌─────────────┐
Created       │ Success 200 │    │ Success 200  │    │ Success 200 │
              +─────────────+    +──────────────+    └─────────────┘
```

---

## Validation Flow

```
User Input
    │
    ▼
Email Validation
    │
    ├─ Check null/empty? ──NO──▶ Continue
    │
    ├─ Check regex pattern? ──NO──▶ Continue
    │
    └─ Check unique? ──NO──▶ Continue
         │
         └─YES──▶ FAIL: Duplicate email
    │
    ▼
Password Validation
    │
    ├─ Check null/empty? ──YES──▶ FAIL: Password required
    │
    └─ Check length ≥ 6? ──YES──▶ Continue
         │
         └─NO──▶ FAIL: Too short
    │
    ▼
Phone Validation
    │
    ├─ Check null? ──YES──▶ FAIL: Phone required
    │
    ├─ Check length = 10? ──NO──▶ FAIL: Wrong digits
    │
    ├─ Check positive? ──NO──▶ FAIL: Negative number
    │
    └─ Check unique? ──NO──▶ Continue
         │
         └─YES──▶ FAIL: Duplicate phone
    │
    ▼
Name Validation
    │
    ├─ Check null/empty? ──YES──▶ FAIL: Name required
    │
    └─ Check length ≥ 2? ──YES──▶ Continue
         │
         └─NO──▶ FAIL: Too short
    │
    ▼
✓ ALL VALIDATIONS PASSED
    │
    ▼
Save to Database
```

---

## Database Transaction Flow

```
┌──────────────────────────────────────────┐
│        Transaction Started               │
│                                          │
│  @Transactional                          │
│  public User createUser(User user)       │
└────────────────────┬─────────────────────┘
                     │
                     ▼
┌──────────────────────────────────────────┐
│      Execute Service Logic               │
│                                          │
│  1. Validate input                       │
│  2. Check duplicates                     │
│  3. Prepare data                         │
└────────────────────┬─────────────────────┘
                     │
                     ▼
┌──────────────────────────────────────────┐
│      Database Operation                  │
│                                          │
│  userRepo.save(user)                     │
│  INSERT INTO user (...)                  │
└────────────────────┬─────────────────────┘
                     │
         ┌───────────┴────────────┐
         │                        │
         ▼                        ▼
      SUCCESS                   ERROR
         │                        │
         │                        ▼
         │                  Exception thrown
         │                        │
         │                        ▼
         │                  ROLLBACK
         │                        │
         │                        ▼
         │                  Undo all changes
         │                        │
         ▼                        ▼
     COMMIT                   Return to caller
         │                        │
         ▼                        ▼
   All changes saved         Application handles
   permanently               error gracefully
```

---

## Error Handling Flow

```
API Request
    │
    ▼
Try Block
    │
    ├─ Service Operation Successful
    │     │
    │     └─▶ buildSuccessResponse()
    │           │
    │           └─▶ Return 200/201 OK
    │
    └─ Exception Thrown
          │
          ├─ IllegalArgumentException
          │     │
          │     └─▶ buildErrorResponse()
          │           │
          │           └─▶ Return 400 Bad Request
          │
          ├─ RuntimeException
          │     │
          │     └─▶ buildErrorResponse()
          │           │
          │           └─▶ Return 404 Not Found
          │
          └─ Generic Exception
                │
                └─▶ buildErrorResponse()
                      │
                      └─▶ Return 500 Internal Server Error

Response Format:
{
  "success": false,
  "message": "Error message",
  "data": null,
  "timestamp": 1705000000000
}
```

---

## Endpoint Categories

```
┌─────────────────────────────────────────────────────┐
│           User Service REST API (23 Endpoints)      │
├─────────────────────────────────────────────────────┤
│                                                     │
│  CREATE (1)                                         │
│  └── POST /api/users                               │
│                                                     │
│  READ (4)                                           │
│  ├── GET /api/users                                │
│  ├── GET /api/users/{id}                           │
│  ├── GET /api/users/email/{email}                  │
│  └── GET /api/users/phone/{phone}                  │
│                                                     │
│  UPDATE (5)                                         │
│  ├── PUT /api/users/{id}                           │
│  ├── PATCH /api/users/{id}/email                   │
│  ├── PATCH /api/users/{id}/phone                   │
│  ├── PATCH /api/users/{id}/password                │
│  └── PATCH /api/users/{id}/role                    │
│                                                     │
│  DELETE (3)                                         │
│  ├── DELETE /api/users/{id}                        │
│  ├── DELETE /api/users/email/{email}               │
│  └── DELETE /api/users                             │
│                                                     │
│  SEARCH & FILTER (5)                               │
│  ├── GET /api/users/role/{role}                    │
│  ├── GET /api/users/count                          │
│  ├── GET /api/users/exists/id/{id}                 │
│  ├── GET /api/users/exists/email/{email}           │
│  └── GET /api/users/exists/phone/{phone}           │
│                                                     │
│  VALIDATION (3)                                     │
│  ├── POST /api/users/validate/email                │
│  ├── POST /api/users/validate/password             │
│  └── POST /api/users/validate/phone                │
│                                                     │
├─────────────────────────────────────────────────────┤
│  Total: 23 Endpoints, 22 Service Methods           │
└─────────────────────────────────────────────────────┘
```

---

## Service Layer Method Mapping

```
UserController
    │
    ├─ POST /users ────────────────▶ createUser(User)
    │
    ├─ GET /users ─────────────────▶ getAllUsers()
    ├─ GET /{id} ──────────────────▶ getUserById(long)
    ├─ GET /email/{email} ─────────▶ getUserByEmail(String)
    ├─ GET /phone/{phone} ─────────▶ getUserByPhone(long)
    │
    ├─ PUT /{id} ───────────────────▶ updateUser(long, User)
    ├─ PATCH /{id}/email ──────────▶ updateUserEmail(long, String)
    ├─ PATCH /{id}/phone ──────────▶ updateUserPhone(long, long)
    ├─ PATCH /{id}/password ───────▶ updateUserPassword(long, String)
    ├─ PATCH /{id}/role ───────────▶ updateUserRole(long, String)
    │
    ├─ DELETE /{id} ────────────────▶ deleteUserById(long)
    ├─ DELETE /email/{email} ──────▶ deleteUserByEmail(String)
    ├─ DELETE / ────────────────────▶ deleteAllUsers()
    │
    ├─ GET /role/{role} ────────────▶ getUsersByRole(String)
    ├─ GET /count ──────────────────▶ getTotalUserCount()
    ├─ GET /exists/id/{id} ─────────▶ userExistsById(long)
    ├─ GET /exists/email/{email} ──▶ userExistsByEmail(String)
    ├─ GET /exists/phone/{phone} ──▶ userExistsByPhone(long)
    │
    ├─ POST /validate/email ───────▶ validateUserEmail(String)
    ├─ POST /validate/password ────▶ validateUserPassword(String)
    └─ POST /validate/phone ───────▶ validateUserPhone(long)
```

---

## Data Flow: User Creation

```
┌─────────────────────────────────────────────────────┐
│                 USER CREATION FLOW                  │
└─────────────────────────────────────────────────────┘

User Form Input
│
│ {
│   "name": "John Doe",
│   "email": "john@example.com",
│   "password": "password123",
│   "phone": 9876543210,
│   "role": "USER"
│ }
│
▼
HTTP POST /api/users
│
▼
UserController.createUser(User user)
│
├─ Try Block
│  │
│  ├─ Log: "Creating new user..."
│  │
│  ├─ Call userService.createUser(user)
│  │  │
│  │  ▼
│  │  UserServiceImpl.createUser(User user)
│  │  │
│  │  ├─ Check: userExistsByEmail(email)? → NO
│  │  ├─ Check: userExistsByPhone(phone)? → NO
│  │  │
│  │  ├─ Validate: validateUserEmail(email) → PASS
│  │  ├─ Validate: validateUserPassword(password) → PASS
│  │  ├─ Validate: validateUserPhone(phone) → PASS
│  │  │
│  │  ├─ Call: userRepo.save(user)
│  │  │  │
│  │  │  ▼
│  │  │  Hibernate
│  │  │  │
│  │  │  ├─ Generate SQL INSERT
│  │  │  │
│  │  │  ├─ Execute: INSERT INTO user(...)
│  │  │  │           VALUES(...)
│  │  │  │           RETURNING id, name, email...
│  │  │  │
│  │  │  ▼
│  │  │  PostgreSQL
│  │  │  │
│  │  │  ├─ Validate constraints
│  │  │  ├─ Insert row
│  │  │  ├─ Generate ID (SERIAL)
│  │  │  │
│  │  │  ▼
│  │  │  Return: User{id: 1, name: "John Doe", ...}
│  │  │
│  │  ├─ Log: "User created successfully with ID: 1"
│  │  │
│  │  ▼
│  │  Return: User object to Controller
│  │
│  ├─ Format Response
│  │  {
│  │    "success": true,
│  │    "message": "User created successfully",
│  │    "data": {
│  │      "id": 1,
│  │      "name": "John Doe",
│  │      "email": "john@example.com",
│  │      "password": "password123",
│  │      "phone": 9876543210,
│  │      "role": "USER"
│  │    },
│  │    "timestamp": 1705000000000
│  │  }
│  │
│  ▼
│  Return ResponseEntity<201 Created>
│
└─ Catch Block
   └─ Log error
   └─ Return error response

HTTP Response to Client
```

---

## Performance Optimization

```
┌──────────────────────────────────────────────────────┐
│        Performance Optimization Strategies           │
├──────────────────────────────────────────────────────┤
│                                                      │
│  1. Batch Processing                                │
│     ├─ Batch Size: 20                               │
│     └─ Reduces DB round trips                       │
│                                                      │
│  2. Fetch Size                                      │
│     ├─ Fetch Size: 50                               │
│     └─ Optimal data retrieval                       │
│                                                      │
│  3. Read-Only Transactions                          │
│     ├─ readOnly = true for GET operations           │
│     └─ Reduces overhead                             │
│                                                      │
│  4. Indexing                                        │
│     ├─ Primary Key: id (auto-indexed)               │
│     ├─ Unique: email (auto-indexed)                 │
│     └─ Unique: phone (auto-indexed)                 │
│                                                      │
│  5. Connection Pooling                              │
│     ├─ Managed by Spring Boot                       │
│     └─ Reuses connections                           │
│                                                      │
│  6. SQL Formatting                                  │
│     ├─ format_sql: true (development)               │
│     └─ show_sql: false (production)                 │
│                                                      │
└──────────────────────────────────────────────────────┘
```

---

**Complete User Service Architecture & Flow Documentation**

Created: January 9, 2026
Version: 1.0.0
Status: ✅ Ready for Reference


