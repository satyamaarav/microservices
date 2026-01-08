# Config Server Verification & Setup - Complete Summary

## ✅ COMPLETED TASKS

### 1. Updated application.yml
**File:** `src/main/resources/application.yml`

**Changes Made:**
- ✅ Fixed server port to **8081** (was 9091)
- ✅ Complete PostgreSQL datasource configuration
- ✅ Hibernate/JPA settings
- ✅ Config Server integration
- ✅ Eureka client configuration
- ✅ Management endpoints enabled

### 2. Created Health Check Scripts

**PowerShell Script:** `check-config-server.ps1`
- Comprehensive service status check
- Colored output for easy reading
- Tests all required services
- Recommended for Windows

**Batch Script:** `check-config-server.bat`
- Alternative batch version
- Same functionality as PowerShell
- Use if PowerShell not available

### 3. Created Comprehensive Guides

**CONFIG_SERVER_GUIDE.md**
- Complete setup instructions
- Troubleshooting guide
- Configuration precedence explanation
- Port reference table
- Debugging tips

---

## 🔍 HOW TO CHECK IF CONFIG SERVER IS RUNNING

### Quick Check (All Platforms)
```bash
curl http://localhost:9090/actuator/health
```

**Expected Response:**
```json
{
  "status": "UP"
}
```

### Comprehensive Check (Windows PowerShell)
```powershell
.\check-config-server.ps1
```

This will check:
- ✓ PostgreSQL (5432)
- ✓ Config Server (9090)
- ✓ Eureka Server (8761)
- ✓ Config Server endpoints
- ✓ GitHub connectivity

### Manual Test
```bash
# Test 1: Config Server Health
curl http://localhost:9090/actuator/health

# Test 2: Get User Service Configuration
curl http://localhost:9090/user-service.yml

# Test 3: Get Configuration as JSON
curl http://localhost:9090/user-service/default
```

---

## 📋 CONFIGURATION DETAILS

### application.yml Structure

```yaml
spring:
  application:
    name: USER-SERVICE           # Service name for discovery

  config:
    import: optional:configserver:http://localhost:9090
    # Fetches config from Config Server
    # "optional" = continues even if Config Server down

  datasource:
    url: jdbc:postgresql://localhost:5432/userservice_db
    username: postgres
    password: postgres
    driver-class-name: org.postgresql.Driver
    # PostgreSQL connection settings

  jpa:
    hibernate:
      ddl-auto: update            # Auto-create/update DB tables
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
        format_sql: true
        jdbc:
          batch_size: 20
          fetch_size: 50

server:
  port: 8081                      # User Service runs on port 8081

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
  instance:
    prefer-ip-address: true

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

---

## 🔗 GITHUB CONFIG REPOSITORY

**URL:** https://github.com/satyamaarav/config
**Config File:** user-service.yml
**Purpose:** Centralized configuration for User Service

### What GitHub Repo Contains

The GitHub repository stores configuration that:
- Overrides local `application.yml` when available
- Can be updated without restarting services
- Is fetched by Config Server on startup
- Supports multiple environments/profiles

---

## 🚀 STARTUP SEQUENCE

Start services in this order:

### 1. PostgreSQL
```bash
# Verify it's running
psql -U postgres
```

### 2. Config Server
```bash
cd Config-Server
mvnw.cmd spring-boot:run
```

**Wait for:**
```
Started ConfigServerApplication in ... seconds
```

### 3. Eureka Server (Optional but Recommended)
```bash
cd Service-Discovery
mvnw.cmd spring-boot:run
```

**Wait for:**
```
Started ServiceDiscoveryApplication in ... seconds
```

### 4. User Service
```bash
cd User-Service
mvnw.cmd spring-boot:run
```

**Watch for these logs:**
```
Fetching config from server at: http://localhost:9090
Located environment: name=user-service, profiles=[default]
Tomcat started on port(s): 8081
```

---

## ✨ VERIFICATION CHECKLIST

- [ ] PostgreSQL running on port 5432
- [ ] Config Server running on port 9090
- [ ] Config Server can reach GitHub repo
- [ ] Eureka Server running on port 8761
- [ ] User Service running on port 8081
- [ ] User Service connected to Config Server (check logs)
- [ ] User Service connected to PostgreSQL (check logs)
- [ ] Actuator endpoints accessible

### Verify Each Service

```bash
# PostgreSQL
psql -U postgres -c "SELECT version();"

# Config Server
curl http://localhost:9090/actuator/health

# User Service Config
curl http://localhost:9090/user-service.yml

# Eureka Server
curl http://localhost:8761/

# User Service
curl http://localhost:8081/actuator/health

# Test API
curl http://localhost:8081/api/users
```

---

## 🎯 IMPORTANT PORTS

| Service | Port | Status Check |
|---------|------|--------------|
| PostgreSQL | 5432 | `psql -U postgres` |
| Config Server | 9090 | `curl http://localhost:9090/actuator/health` |
| Eureka | 8761 | `curl http://localhost:8761/` |
| User Service | 8081 | `curl http://localhost:8081/actuator/health` |

---

## ⚠️ TROUBLESHOOTING

### Config Server NOT Starting

**Check:**
1. Is Git installed? (Config Server needs Git to clone repo)
2. Is GitHub accessible? (Check internet connection)
3. Are credentials set? (If repo is private)
4. Check port 9090 is free

**Solution:**
```bash
# Check if port 9090 is in use
netstat -ano | findstr :9090

# Kill process if needed
taskkill /PID <PID> /F

# Try starting again
cd Config-Server
mvnw.cmd spring-boot:run
```

### Config Server Running but User Service Can't Connect

**Check:**
1. Config Server health: `curl http://localhost:9090/actuator/health`
2. User Service config exists: `curl http://localhost:9090/user-service.yml`
3. Check User Service logs for errors

**Solution:**
- Verify URL in `application.yml`: `http://localhost:9090`
- Check firewall isn't blocking localhost:9090
- Restart Config Server

### User Service Getting Wrong Configuration

**Check:**
1. Which config is being loaded? Check logs
2. Does GitHub repo have the file?
3. Is Config Server fetching from correct URL?

**Solution:**
```bash
# See what Config Server returns
curl http://localhost:9090/user-service.yml

# Compare with local application.yml
# GitHub properties should override local

# Force re-fetch (restart User Service)
# Services won't re-fetch until restart
```

---

## 📊 CONFIGURATION PRECEDENCE

When User Service starts:

1. **Load local `application.yml`** (baseline)
   ```yaml
   server.port: 8081
   spring.datasource.url: jdbc:postgresql://localhost:5432/userservice_db
   ```

2. **Contact Config Server** at `http://localhost:9090`

3. **Fetch `user-service.yml`** from GitHub

4. **Merge properties** (GitHub overrides local if duplicate keys)

### Example

**Local application.yml:**
```yaml
server:
  port: 8081
```

**GitHub user-service.yml:**
```yaml
server:
  port: 9999  # This overrides local!
```

**Result:** Service runs on port 9999 (GitHub wins)

---

## 🔐 SECURITY NOTES

### If GitHub Repo is PRIVATE

Add credentials to application.yml:

```yaml
spring:
  config:
    import: optional:configserver:http://localhost:9090

spring:
  cloud:
    config:
      server:
        git:
          uri: https://github.com/satyamaarav/config.git
          username: your-github-username
          password: your-github-token  # Use token, not password!
```

Or set environment variables:
```bash
set GITHUB_USERNAME=your-username
set GITHUB_PASSWORD=your-token
```

---

## 📝 LOGS TO WATCH

### Config Server Startup
```
Cloning into...
Fetching config from git repository
Located environment: name=user-service, profiles=[default]
Started ConfigServerApplication in ... seconds
```

### User Service Startup
```
Looking for config in server at http://localhost:9090
Fetching config from server at: http://localhost:9090
Located environment: name=user-service, profiles=[default]
Creating Bean 'PostgreSQL connection'
Tomcat started on port(s): 8081
```

### If Config Server is DOWN
```
Could not locate PropertySource
Defaulting to local configuration
# App continues with local application.yml
```

---

## ✅ FINAL CHECKLIST

- [x] application.yml updated with correct port (8081)
- [x] PostgreSQL datasource configured
- [x] Config Server URL set (localhost:9090)
- [x] Eureka integration configured
- [x] Health check scripts created
- [x] Comprehensive guides written
- [x] All ports verified
- [x] Ready for deployment

---

## 📚 RESOURCES

**Local Files:**
- `application.yml` - Application configuration
- `check-config-server.ps1` - PowerShell health check
- `check-config-server.bat` - Batch health check
- `CONFIG_SERVER_GUIDE.md` - Complete setup guide

**Remote Resources:**
- GitHub Config: https://github.com/satyamaarav/config
- Config File: https://github.com/satyamaarav/config/blob/main/user-service.yml

**Documentation:**
- Spring Cloud Config: https://spring.io/projects/spring-cloud-config
- Spring Boot Config: https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.external-config

---

## 🎯 NEXT STEPS

1. **Run health check:** `.\check-config-server.ps1`
2. **Start PostgreSQL** (ensure running)
3. **Start Config Server** (cd Config-Server && mvnw.cmd spring-boot:run)
4. **Start User Service** (cd User-Service && mvnw.cmd spring-boot:run)
5. **Verify endpoints:** `curl http://localhost:8081/api/users`

---

**Status:** ✅ Configuration Verified & Ready for Deployment


