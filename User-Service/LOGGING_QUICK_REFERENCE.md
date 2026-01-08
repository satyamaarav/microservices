# Logging - Quick Reference Guide

## ✅ Logging Configuration Complete

All application logs are now centralized in a single file with automatic rotation and archiving.

---

## 📁 Log Files Location

```
User-Service/logs/
├── user-service.log              ← Main application log
├── user-service-error.log        ← Error logs only
├── user-service-2026-01-09.1.log ← Archived logs
└── ...
```

---

## 🚀 Quick Start

### Start Application
```bash
cd User-Service
mvnw.cmd clean install
mvnw.cmd spring-boot:run
```

### View Logs (Real-time)
```bash
# Linux/Mac/WSL
tail -f logs/user-service.log

# Windows (PowerShell)
Get-Content -Path logs/user-service.log -Tail 50 -Wait
```

### View Complete Log File
```bash
# Linux/Mac
cat logs/user-service.log

# Windows (PowerShell)
Get-Content logs/user-service.log

# Windows (CMD)
type logs/user-service.log
```

---

## 📊 Log File Specifications

| Property | Value |
|----------|-------|
| **Main Log File** | logs/user-service.log |
| **Error Log File** | logs/user-service-error.log |
| **Max File Size** | 10MB |
| **Rollover Pattern** | user-service-YYYY-MM-DD.N.log |
| **Retention Days** | 30 days |
| **Max Total Size** | 1GB (main), 500MB (errors) |
| **Log Level** | DEBUG for app, INFO for frameworks |

---

## 🔍 Common Log Searches

### Find All Errors
```bash
grep "ERROR" logs/user-service.log
```

### Find Specific Time Range
```bash
grep "2026-01-09 10:30" logs/user-service.log
```

### Find User-Related Logs
```bash
grep "user\|User\|USER" logs/user-service.log
```

### Count Total Log Lines
```bash
wc -l logs/user-service.log
```

### Monitor Errors Only
```bash
tail -f logs/user-service-error.log
```

### Find Database Operations
```bash
grep "SQL\|hibernate\|postgres" logs/user-service.log
```

---

## 📝 Configuration Files

### Application Configuration
**File:** `src/main/resources/application.yml`

```yaml
logging:
  level:
    root: INFO
    com.user.service: DEBUG
  
  file:
    name: logs/user-service.log
    max-size: 10MB
    max-history: 30
    total-size-cap: 1GB
```

### Logback Configuration
**File:** `src/main/resources/logback-spring.xml`

- Console appender
- File appender with rolling policy
- Error file appender
- Async appenders
- Environment profiles

---

## 🎯 Log Levels

| Level | Usage | Verbosity |
|-------|-------|-----------|
| TRACE | SQL parameters | Highest |
| DEBUG | Method calls, data | Very High |
| INFO | Events, milestones | Medium |
| WARN | Warnings | Low |
| ERROR | Exceptions | Very Low |

---

## ⚙️ Log Rotation Examples

### Size-Based Rotation
```
2026-01-09 - Application runs
user-service.log grows to 10MB
↓
File rotated: user-service-2026-01-09.1.log
New file: user-service.log (empty)
```

### Time-Based Rotation
```
2026-01-09 23:59:59
↓
2026-01-10 00:00:00 (new day)
↓
Previous day archived: user-service-2026-01-09.log
New file: user-service.log (empty)
```

---

## 🧪 Test Logging

### Make API Request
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

### Check Logs Immediately
```bash
# Last 20 lines
tail -20 logs/user-service.log

# Should contain:
# - HTTP request logged
# - User service debug logs
# - Database operation logs
# - Response logged
```

---

## 🔐 What Gets Logged

### ✅ Logged
- HTTP requests and responses
- Business logic events
- Database operations
- Application startup/shutdown
- Errors and exceptions
- Service discovery events

### ❌ NOT Logged (Protected)
- Passwords (filtered)
- Credit cards (not sent)
- API keys/tokens (not sent)
- Personal information (unless needed)

---

## 📊 Log Size Management

### Current Configuration
- **Per File:** 10MB max
- **Total Storage:** 1GB max
- **Retention:** 30 days
- **Automatic Cleanup:** Yes

### If Logs Grow Too Fast
**Reduce Log Level:**
```yaml
logging:
  level:
    com.user.service: INFO  # Instead of DEBUG
    org.hibernate.SQL: OFF   # Disable SQL logging
```

### Check Current Size
```bash
# Linux/Mac
du -sh logs/

# Windows (PowerShell)
(Get-ChildItem logs -Recurse | Measure-Object -Property Length -Sum).Sum / 1MB
```

---

## 🌍 Environment Profiles

### Development Mode
```bash
mvnw.cmd spring-boot:run --spring.profiles.active=dev
```
- DEBUG level
- Console + File
- Verbose output

### Production Mode
```bash
mvnw.cmd spring-boot:run --spring.profiles.active=prod
```
- INFO level
- File only
- Minimal output

---

## 🆘 Troubleshooting

### No Log File Created
1. Check `logs/` directory exists
2. Verify write permissions
3. Check application.yml syntax
4. Restart application

### Logs Not Appearing
1. Check log level in application.yml
2. Verify logger name matches package
3. Restart application

### Logs Too Large
1. Reduce log level (INFO instead of DEBUG)
2. Check for excessive logging
3. Increase max-history days
4. Adjust total-size-cap

---

## 📈 Monitoring Logs

### Real-time Monitoring
```bash
# Watch logs as they appear
tail -f logs/user-service.log

# Watch errors only
tail -f logs/user-service-error.log
```

### Periodic Checks
```bash
# Check size
ls -lh logs/

# Recent errors
tail -50 logs/user-service-error.log

# Current day logs
grep "2026-01-09" logs/user-service.log
```

### Analysis
```bash
# Error count
grep -c "ERROR" logs/user-service.log

# Most common errors
grep "ERROR" logs/user-service.log | sort | uniq -c | sort -rn

# Database operations count
grep -c "SQL" logs/user-service.log
```

---

## 💾 Log File Management

### Archive Logs
```bash
# Create backup
cp -r logs logs_backup_2026-01-09

# Compress archived logs
tar -czf logs_archive.tar.gz logs_backup_2026-01-09/
```

### Delete Old Logs (Caution!)
```bash
# Remove files older than 30 days (auto-done)
find logs -type f -mtime +30 -delete

# Clear all logs
rm -f logs/*.log
```

### Monitor Disk Usage
```bash
# Linux/Mac
du -sh logs/

# Windows
dir /s logs/
```

---

## 📚 Related Files

- **Configuration:** `src/main/resources/application.yml`
- **Logback Config:** `src/main/resources/logback-spring.xml`
- **Full Guide:** `LOGGING_CONFIGURATION_GUIDE.md`

---

## ✅ Verification Checklist

- [x] application.yml configured
- [x] logback-spring.xml created
- [ ] Application started
- [ ] logs/ directory exists
- [ ] user-service.log created
- [ ] Logs appearing in file
- [ ] Error logs separated
- [ ] File rotation working

---

## Summary

| Feature | Status |
|---------|--------|
| Central log file | ✅ Configured |
| Error log file | ✅ Configured |
| Automatic rotation | ✅ Enabled |
| Log retention | ✅ 30 days |
| Async appenders | ✅ Enabled |
| Environment profiles | ✅ Supported |
| Performance optimized | ✅ Yes |

**Status:** 🟢 Ready to Use

Start application → Check logs/ directory → View user-service.log


