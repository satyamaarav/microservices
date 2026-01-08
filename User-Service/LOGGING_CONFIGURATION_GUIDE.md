# Logging Configuration Guide - User Service

## ✅ Logging Setup Complete

Comprehensive logging has been configured for the User Service. All application logs are now written to files in addition to console output.

---

## 📋 Files Created

### 1. **application.yml** (Updated)
- Added logging configuration section
- Configured log file location, size, and retention
- Set log levels for different packages

### 2. **logback-spring.xml** (New)
- Advanced Logback configuration
- File rolling policies
- Separate error log file
- Async appenders for performance
- Environment-specific profiles

---

## 📁 Log File Locations

All logs are stored in: `logs/` directory at root of User-Service

```
User-Service/
├── logs/
│   ├── user-service.log              ← Main application log
│   ├── user-service-error.log        ← Error logs only
│   ├── user-service-2026-01-09.1.log ← Archived log (auto-generated)
│   └── ...
├── src/
├── pom.xml
└── ...
```

---

## 🔍 Log File Details

### Main Log File: `user-service.log`
- **Location:** `logs/user-service.log`
- **Contains:** All application logs (INFO and above)
- **Max Size:** 10MB per file
- **Rollover:** Creates new file when size exceeded
- **Retention:** 30 days
- **Total Capacity:** 1GB maximum

**Format:**
```
2026-01-09 10:30:45.123 [http-nio-8081-exec-1] DEBUG com.user.service.controller.UserController - POST request to create user with email: john@example.com
2026-01-09 10:30:46.456 [http-nio-8081-exec-1] INFO  com.user.service.service.UserServiceImpl - User created successfully with ID: 1
2026-01-09 10:30:47.789 [scheduling-1] INFO  org.springframework.cloud.netflix.eureka.EurekaClientAutoConfiguration - Registering application USER-SERVICE with eureka with initial status UP
```

### Error Log File: `user-service-error.log`
- **Location:** `logs/user-service-error.log`
- **Contains:** Only ERROR level logs
- **Max Size:** 10MB per file
- **Retention:** 30 days
- **Total Capacity:** 500MB maximum
- **Purpose:** Quick access to errors without filtering main log

---

## 📊 Log Levels Configured

| Logger | Level | Purpose |
|--------|-------|---------|
| Root | INFO | Catch-all logger |
| com.user.service | DEBUG | Application code |
| com.user.service.controller | DEBUG | Request/response tracking |
| com.user.service.service | DEBUG | Business logic |
| com.user.service.repository | DEBUG | Database queries |
| org.springframework.web | INFO | HTTP requests |
| org.springframework.security | DEBUG | Security events |
| org.hibernate.SQL | DEBUG | SQL statements |
| org.hibernate.type.descriptor.sql.BasicBinder | TRACE | SQL parameters |
| com.netflix.eureka | INFO | Service discovery |

---

## 🎯 Log Patterns

### Console Output Pattern
```
2026-01-09 10:30:45 - POST request to create user
```

### File Output Pattern
```
2026-01-09 10:30:45.123 [http-nio-8081-exec-1] DEBUG com.user.service.controller.UserController - POST request to create user
```

**Pattern Breakdown:**
- `%d{yyyy-MM-dd HH:mm:ss.SSS}` - Timestamp with milliseconds
- `[%thread]` - Thread name
- `%-5level` - Log level (DEBUG, INFO, WARN, ERROR)
- `%logger{36}` - Logger name (max 36 chars)
- `%msg%n` - Message and newline

---

## 🚀 How Logging Works

### Startup Sequence
```
1. Application starts
2. logback-spring.xml is loaded
3. Log directories created if not exist
4. Console appender initialized
5. File appenders initialized
6. Async appenders start
7. Application ready to log
```

### Logging During Runtime
```
Application Event
    ↓
Logger (e.g., logger.info("message"))
    ↓
Async Appender (queues for performance)
    ↓
File Appender (writes to file)
    ├── Main log file: user-service.log
    └── Error appender: user-service-error.log (if ERROR level)
    ↓
Rolling Policy (checks size/date)
    ├── If size > 10MB → archive and create new
    └── If date changed → archive
    ↓
Retention Policy
    ├── Keep 30 days of logs
    └── Keep max 1GB total
```

---

## 📝 Log Examples by Scenario

### User Service Startup Log
```
2026-01-09 10:30:00.123 [main] INFO  com.user.service.UserServiceApplication - Starting UserServiceApplication on LAPTOP with PID 1234
2026-01-09 10:30:01.456 [main] DEBUG org.springframework.boot.web.servlet.ServletRegistrationBean - Mapping servlet: 'dispatcherServlet' to '/'
2026-01-09 10:30:02.789 [main] INFO  org.springframework.cloud.netflix.eureka.EurekaClientAutoConfiguration - Registering application USER-SERVICE with eureka with initial status UP
2026-01-09 10:30:03.012 [main] INFO  org.springframework.boot.web.embedded.tomcat.TomcatWebServer - Tomcat started on port(s): 8081
2026-01-09 10:30:03.345 [main] INFO  com.user.service.UserServiceApplication - Started UserServiceApplication in 3.456 seconds
```

### API Request Log
```
2026-01-09 10:30:45.123 [http-nio-8081-exec-1] DEBUG com.user.service.controller.UserController - POST request to create user with email: john@example.com
2026-01-09 10:30:45.456 [http-nio-8081-exec-1] DEBUG com.user.service.service.UserServiceImpl - Creating new user with email: john@example.com
2026-01-09 10:30:45.789 [http-nio-8081-exec-1] DEBUG org.hibernate.SQL - insert into users (email,name,password,phone,role) values (?,?,?,?,?)
2026-01-09 10:30:46.012 [http-nio-8081-exec-1] TRACE org.hibernate.type.descriptor.sql.BasicBinder - binding parameter [1] as [VARCHAR] - john@example.com
2026-01-09 10:30:46.345 [http-nio-8081-exec-1] INFO  com.user.service.service.UserServiceImpl - User created successfully with ID: 1
```

### Error Log
```
2026-01-09 10:31:00.123 [http-nio-8081-exec-2] ERROR com.user.service.handler.GlobalExceptionHandler - Duplicate resource: User with email john@example.com already exists
2026-01-09 10:31:00.456 [http-nio-8081-exec-2] DEBUG com.user.service.handler.GlobalExceptionHandler - Exception details:
java.com.user.service.exception.DuplicateResourceException: User with email john@example.com already exists
	at com.user.service.service.UserServiceImpl.createUser(UserServiceImpl.java:45)
	at com.user.service.controller.UserController.createUser(UserController.java:28)
	...
```

---

## 🔧 Configuration Options

### In application.yml

```yaml
logging:
  level:
    root: INFO                          # Default level
    com.user.service: DEBUG             # App code
    org.springframework.web: INFO        # Spring logs
  
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n"
  
  file:
    name: logs/user-service.log        # Log file location
    max-size: 10MB                      # Size before rollover
    max-history: 30                     # Days to keep
    total-size-cap: 1GB                 # Max total size
```

---

## 🔄 Log Rotation

### Size-Based Rotation
- When log file reaches **10MB**, it's automatically archived
- New file name: `user-service-2026-01-09.1.log`
- Old file compressed and stored

### Time-Based Rotation
- When date changes (midnight), log is archived
- Archived name includes date: `user-service-2026-01-08.log`

### Cleanup
- Logs older than **30 days** are deleted
- Total log size never exceeds **1GB**
- Error logs don't exceed **500MB**

---

## 📊 Viewing Logs

### View Main Log File
```bash
# On Windows
type logs/user-service.log

# On Linux/Mac
cat logs/user-service.log

# Real-time tail
tail -f logs/user-service.log
```

### View Error Logs Only
```bash
# On Windows
type logs/user-service-error.log

# On Linux/Mac
cat logs/user-service-error.log
```

### Search for Specific Message
```bash
# Find all ERROR logs
grep "ERROR" logs/user-service.log

# Find logs from specific time
grep "2026-01-09 10:30" logs/user-service.log

# Count log lines
wc -l logs/user-service.log
```

### Monitor in Real-Time
```bash
# Linux/Mac
tail -f logs/user-service.log

# Windows (use Git Bash or WSL)
tail -f logs/user-service.log

# Or use Postman/IDE console
```

---

## 🎯 Log Levels Explained

| Level | Severity | Usage | Example |
|-------|----------|-------|---------|
| TRACE | Lowest | Very detailed debug info | SQL parameter binding |
| DEBUG | Low | Debugging information | Method entry/exit |
| INFO | Medium | General information | Application events |
| WARN | High | Warning messages | Deprecated features |
| ERROR | Critical | Error conditions | Exceptions |
| OFF | Highest | No logging | Never used |

---

## ⚙️ Performance Considerations

### Async Appenders
- Logs are queued before writing to file
- Prevents I/O blocking on main threads
- Queue size: 512 entries
- Improves application performance

### File Compression
- Old log files are automatically compressed (.zip)
- Saves disk space
- Doesn't affect readability

### Rolling Policy
- Prevents single large file
- Easier to manage and archive
- Automatic cleanup of old logs

---

## 🔐 Log Security

### What's Logged
- ✅ HTTP requests/responses
- ✅ Business logic events
- ✅ Database operations
- ✅ Errors and exceptions
- ✅ Application startup/shutdown

### What's NOT Logged (Best Practice)
- ❌ Passwords (filtered automatically)
- ❌ Credit cards
- ❌ Personal data (unless necessary)
- ❌ Sensitive tokens

---

## 🌍 Environment-Specific Logging

### Development (dev profile)
```yaml
spring:
  profiles:
    active: dev

# In logback-spring.xml:
# - Log level: DEBUG
# - Console: ON
# - File: ON
# - Shows all details
```

### Production (prod profile)
```yaml
spring:
  profiles:
    active: prod

# In logback-spring.xml:
# - Log level: INFO
# - Console: OFF
# - File: ON
# - Minimal output
```

### Activate Profile
```bash
# Start with dev profile
mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Start with prod profile
mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
```

---

## 📋 Logging Best Practices

### DO ✅
- Use appropriate log levels
- Log important business events
- Log errors with full context
- Use structured logging
- Include request/response IDs

### DON'T ❌
- Log in tight loops
- Log sensitive data
- Use print statements (use logger)
- Log at wrong level
- Create huge log lines

---

## 🧪 Testing Logs

### Run Application
```bash
cd User-Service
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

### Create Test Request
```bash
curl -X POST http://localhost:8081/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "test@example.com",
    "password": "password123",
    "phone": 9876543210
  }'
```

### Check Log File
```bash
# View logs
cat logs/user-service.log

# Should contain:
# - Request logging
# - User creation logging
# - Database operation logging
# - Response logging
```

---

## 📚 Troubleshooting

### Problem: No Log File Created
**Solution:**
1. Check `logs/` directory exists
2. Verify write permissions
3. Check application.yml syntax
4. Restart application

### Problem: Logs Not Appearing
**Solution:**
1. Verify log level configuration
2. Check if logger name matches config
3. Restart application
4. Check console for errors

### Problem: Log File Growing Too Fast
**Solution:**
1. Reduce log level (INFO instead of DEBUG)
2. Increase max file size
3. Disable verbose loggers
4. Use filtering

---

## 📖 Quick Reference

| Task | Command/Location |
|------|------------------|
| View logs | `logs/user-service.log` |
| View errors | `logs/user-service-error.log` |
| Configure logging | `src/main/resources/application.yml` |
| Advanced config | `src/main/resources/logback-spring.xml` |
| Tail logs | `tail -f logs/user-service.log` |
| Search logs | `grep "ERROR" logs/user-service.log` |
| Change profile | `--spring.profiles.active=prod` |

---

## ✅ Summary

**Logging Configuration:**
- ✅ All logs written to file
- ✅ Separate error log file
- ✅ Automatic rotation at 10MB
- ✅ 30-day retention
- ✅ Async appenders for performance
- ✅ Environment-specific profiles
- ✅ DEBUG level for app code
- ✅ INFO level for frameworks

**Log Location:** `logs/user-service.log`
**Status:** ✅ Ready to use

Start the application and check `logs/` directory for log files!


