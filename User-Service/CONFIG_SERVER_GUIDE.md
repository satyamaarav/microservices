# Config Server Setup & Verification Guide

## Overview

Your User Service is configured to pull properties from a **Spring Cloud Config Server** that reads from a GitHub repository.

**Configuration Hierarchy:**
1. **Primary:** GitHub Repository (https://github.com/satyamaarav/config)
2. **Secondary:** Local `application.yml` (fallback if Config Server is unavailable)

---

## Config Server URL

**GitHub Repository:** https://github.com/satyamaarav/config
**Config File:** user-service.yml
**Config Server URL:** http://localhost:9090

---

## Current application.yml Configuration

```yaml
spring:
  config:
    import: optional:configserver:http://localhost:9090
```

This tells the application:
- Try to connect to Config Server at `http://localhost:9090`
- If it fails, use local `application.yml` (optional = true)
- Load properties with prefix matching application name (USER-SERVICE)

---

## How to Check Config Server Status

### Option 1: PowerShell Script (Recommended)
```powershell
.\check-config-server.ps1
```

### Option 2: Batch Script
```batch
check-config-server.bat
```

### Option 3: Manual Commands

#### Check if Config Server is running
```bash
curl http://localhost:9090/actuator/health
```

Expected response:
```json
{
  "status": "UP"
}
```

#### Get User Service Configuration
```bash
# JSON format
curl http://localhost:9090/user-service/default

# YAML format
curl http://localhost:9090/user-service.yml
```

---

## Prerequisite: Start Required Services

### 1. PostgreSQL
```bash
# On Windows, make sure PostgreSQL service is running
# Or start from command line:
psql -U postgres

# Create database if not exists:
CREATE DATABASE userservice_db;
```

### 2. Config Server
```bash
cd C:\Users\sachi\OneDrive\Desktop\Microservices\Config-Server
mvnw.cmd spring-boot:run
```

**Expected output:**
```
Tomcat started on port(s): 8888 with context path ''
Started ConfigServerApplication in ... seconds
```

**Verify it's running:**
```bash
curl http://localhost:8888/actuator/health
```

### 3. Eureka Service Discovery (Optional but Recommended)
```bash
cd C:\Users\sachi\OneDrive\Desktop\Microservices\Service-Discovery
mvnw.cmd spring-boot:run
```

**Expected output:**
```
Tomcat started on port(s): 8761 with context path '/eureka'
Started ServiceDiscoveryApplication in ... seconds
```

### 4. User Service
```bash
cd C:\Users\sachi\OneDrive\Desktop\Microservices\User-Service
mvnw.cmd spring-boot:run
```

---

## Configuration Precedence

When User Service starts, it will:

1. **Load `application.yml`** (local, highest priority)
2. **Try to contact Config Server** at `http://localhost:9090`
3. **Fetch** `user-service.yml` from GitHub
4. **Merge** properties (GitHub properties override local if specified)

### If Config Server is DOWN:
- Application still starts (because `import: optional:configserver...`)
- Uses local `application.yml` as fallback
- **Warning:** External configuration won't be applied

### If Config Server is UP:
- Application fetches latest config from GitHub
- GitHub config takes precedence
- If properties conflict, GitHub wins

---

## Your GitHub Config

**File:** https://github.com/satyamaarav/config/blob/main/user-service.yml

Common configurations in GitHub:
- Database credentials
- Server ports
- Logging levels
- Feature flags
- External service URLs

---

## Troubleshooting

### Problem: "Failed to connect to Config Server"

**Check 1:** Is Config Server running?
```bash
curl http://localhost:9090/actuator/health
```

**Check 2:** Is the port correct?
- Config Server should run on port **8888** or **9090**
- Check application.yml URL

**Check 3:** Is GitHub accessible?
```bash
ping github.com
curl https://api.github.com/repos/satyamaarav/config
```

**Check 4:** Are credentials correct?
- Config Server might need GitHub credentials
- Check Config Server's `application.properties` or `application.yml`

### Problem: "Config Server returns empty or wrong properties"

**Check 1:** Does GitHub repo have the file?
- URL: https://github.com/satyamaarav/config/blob/main/user-service.yml
- File should exist and be readable

**Check 2:** Is file path correct?
- Naming convention: `{application-name}.yml` or `{application-name}.properties`
- Your app name: `USER-SERVICE`
- File name: `user-service.yml` (case-insensitive)

**Check 3:** Is content valid YAML?
- Check for syntax errors
- Indentation matters in YAML

### Problem: "Fallback to local application.yml"

This is OK! It means:
- Config Server is down (optional, so app continues)
- Local `application.yml` will be used
- You might be missing GitHub properties

**Solution:**
1. Ensure Config Server is running
2. Check logs: "Looking for application.yml config in Config Server"

---

## Configuration Files Location

```
Microservices/
├── Config-Server/
│   └── src/main/resources/
│       └── application.properties  (Config Server config)
│
├── User-Service/
│   └── src/main/resources/
│       └── application.yml         (Local fallback)
│
└── (GitHub)
    └── user-service.yml            (Config Server fetches from here)
```

---

## Important Ports

| Service | Port | URL |
|---------|------|-----|
| PostgreSQL | 5432 | localhost:5432 |
| Eureka | 8761 | http://localhost:8761 |
| Config Server | 8888 | http://localhost:8888 |
| Config Server | 9090 | http://localhost:9090 |
| User Service | 8081 | http://localhost:8081 |

---

## Testing the Setup

### Test 1: Start Config Server
```bash
cd Config-Server
mvnw.cmd spring-boot:run
```

### Test 2: Verify Config Server
```bash
# Should return {"status":"UP"}
curl http://localhost:9090/actuator/health

# Should return user-service configuration
curl http://localhost:9090/user-service.yml
```

### Test 3: Check GitHub Access
```bash
# Should work if repo is public
curl https://raw.githubusercontent.com/satyamaarav/config/main/user-service.yml
```

### Test 4: Start User Service
```bash
cd User-Service
mvnw.cmd spring-boot:run
```

### Test 5: Check User Service Logs
Look for these lines:
```
Fetching config from server at: http://localhost:9090
Located environment: name=user-service, profiles=[default]
```

If you see:
```
Could not locate PropertySource
```
Config Server is down but application continues (optional config).

---

## Debugging Configuration Issues

### Enable Debug Logging

Add to `application.yml`:
```yaml
logging:
  level:
    org.springframework.cloud.config.client: DEBUG
    org.springframework.boot.env: DEBUG
```

### Check Effective Configuration

Add endpoint to see what properties were loaded:
```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,configprops,env
```

Then visit:
```
http://localhost:8081/actuator/env
```

This shows all loaded properties and their sources.

---

## Summary

✅ **Config Server URL:** http://localhost:9090
✅ **GitHub Repo:** https://github.com/satyamaarav/config
✅ **Config File:** user-service.yml
✅ **Fallback:** Local application.yml (if Config Server down)
✅ **Optional:** `optional:configserver` means app starts even if server is down

To verify everything is working:
1. Run PowerShell script: `.\check-config-server.ps1`
2. Or manually: `curl http://localhost:9090/actuator/health`

If Config Server is down, check logs for details!


