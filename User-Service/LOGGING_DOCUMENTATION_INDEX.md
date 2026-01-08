# Logging Configuration - Documentation Index

## 📚 Documentation Files

This index helps you navigate all logging-related documentation for the User Service.

---

## 🔍 Quick Navigation

### For Quick Start → **LOGGING_QUICK_REFERENCE.md**
- Common commands
- Quick examples
- Troubleshooting
- File locations

### For Comprehensive Info → **LOGGING_CONFIGURATION_GUIDE.md**
- Detailed explanation
- All features explained
- Best practices
- Security considerations

### For Overview → **LOGGING_IMPLEMENTATION_SUMMARY.md**
- What was implemented
- Configuration details
- Examples
- Next steps

### For Visual Summary → **LOGGING_FINAL_SUMMARY.txt**
- Visual overview
- Feature highlights
- Quick setup
- Monitoring guide

---

## 📖 Documentation Details

### 1. LOGGING_QUICK_REFERENCE.md
**Best for:** Fast lookup, quick commands

**Contains:**
- Quick start instructions
- Common commands (tail, grep, etc.)
- Log file specifications
- Troubleshooting quick fixes
- Configuration snippets

**Read this if:** You want quick answers without detailed explanations

---

### 2. LOGGING_CONFIGURATION_GUIDE.md
**Best for:** In-depth understanding

**Contains:**
- Complete setup explanation
- How logging works
- Log levels detailed
- Log patterns explained
- Rotation policies
- Performance considerations
- Security guidelines
- Testing procedures
- Troubleshooting with solutions
- Code examples

**Read this if:** You want to understand everything about logging

---

### 3. LOGGING_IMPLEMENTATION_SUMMARY.md
**Best for:** Overview of what was done

**Contains:**
- Implementation details
- Files created/modified
- Configuration details
- Key features
- Usage examples
- Next steps
- Implementation checklist

**Read this if:** You want to know what was implemented

---

### 4. LOGGING_FINAL_SUMMARY.txt
**Best for:** Quick visual reference

**Contains:**
- Visual organization
- Quick start guide
- Example log output
- Monitoring checklist
- Useful commands
- Environment profiles

**Read this if:** You prefer visual/structured information

---

## 🗂️ Configuration Files

### application.yml
**Location:** `src/main/resources/application.yml`

**Logging Configuration:**
```yaml
logging:
  level:
    root: INFO
    com.user.service: DEBUG
    org.springframework.web: INFO
    org.hibernate.SQL: DEBUG
  
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss.SSS} [%thread] %-5level %logger{36} - %msg%n"
  
  file:
    name: logs/user-service.log
    max-size: 10MB
    max-history: 30
    total-size-cap: 1GB
```

---

### logback-spring.xml
**Location:** `src/main/resources/logback-spring.xml`

**Contains:**
- Console appender
- File appender with rolling policy
- Error file appender
- Async appenders
- Logger configurations
- Environment profiles (dev/prod)

---

## 📁 Log File Locations

All logs stored in: `logs/` directory

```
User-Service/
├── logs/
│   ├── user-service.log              ← Main log
│   ├── user-service-error.log        ← Errors only
│   ├── user-service-2026-01-09.1.log ← Archived
│   └── ...
├── src/
│   └── main/
│       └── resources/
│           ├── application.yml       ← Config
│           └── logback-spring.xml    ← Logback config
├── pom.xml
└── ...
```

---

## 🚀 Getting Started

### 1. View Logs
```bash
# Real-time monitoring
tail -f logs/user-service.log

# View complete log
cat logs/user-service.log

# View last 50 lines
tail -50 logs/user-service.log
```

### 2. Search Logs
```bash
# Find errors
grep "ERROR" logs/user-service.log

# Find specific message
grep "User created" logs/user-service.log

# Count entries
wc -l logs/user-service.log
```

### 3. Monitor
```bash
# Watch in real-time
tail -f logs/user-service.log

# Watch errors only
tail -f logs/user-service-error.log

# Check size
du -sh logs/
```

---

## 🎯 Common Tasks

| Task | Command | Documentation |
|------|---------|-----------------|
| View logs | `tail -f logs/user-service.log` | Quick Ref |
| Search errors | `grep "ERROR" logs/user-service.log` | Quick Ref |
| Check size | `du -sh logs/` | Quick Ref |
| Change log level | Edit application.yml | Config Guide |
| View error logs | `tail -f logs/user-service-error.log` | Quick Ref |
| Configure rotation | Edit logback-spring.xml | Config Guide |
| Monitor performance | Review async config | Implementation Ref |

---

## 📊 Key Statistics

| Metric | Value |
|--------|-------|
| Main Log File | logs/user-service.log |
| Error Log File | logs/user-service-error.log |
| Max File Size | 10MB |
| Retention Period | 30 days |
| Total Capacity | 1GB (main), 500MB (errors) |
| Log Level (App) | DEBUG |
| Log Level (Default) | INFO |
| Async Queue Size | 512 entries |

---

## 🔧 Configuration Reference

### Log Levels
```
TRACE   → SQL parameters (most verbose)
DEBUG   → Method calls, debugging info
INFO    → Important events
WARN    → Warning messages
ERROR   → Error conditions (least verbose)
```

### Common Patterns
```
%d{format}     → Date/Time
%thread        → Thread name
%-5level       → Log level
%logger{length}→ Logger name
%msg           → Message
%n             → Newline
```

### Rotation Policy
```
Size-based:    Every 10MB
Time-based:    Every midnight
Retention:     30 days
Max total:     1GB
```

---

## 💡 Tips & Tricks

### Tail with Filtering
```bash
# Only errors
tail -f logs/user-service.log | grep ERROR

# Only user-related logs
tail -f logs/user-service.log | grep -i user

# Real-time with line numbers
tail -f logs/user-service.log | nl
```

### Search Across Multiple Files
```bash
# Search all logs
grep "ERROR" logs/*.log

# Count errors in all files
grep -c "ERROR" logs/*.log | awk -F: '{sum+=$2} END {print sum}'
```

### Monitor Disk Usage
```bash
# Total size
du -sh logs/

# Per file
ls -lh logs/

# Top 5 largest
du -sh logs/* | sort -rh | head -5
```

---

## 🔐 Security Notes

### What's Logged
- HTTP requests/responses
- Business logic operations
- Database operations
- Errors and exceptions

### What's Protected
- Passwords (auto-filtered)
- Credit cards (not sent)
- API tokens (protected)
- Personal data (when needed)

---

## 🆘 Troubleshooting Quick Guide

| Problem | Quick Solution | Full Info |
|---------|----------------|----|
| No log file | Check logs/ directory, restart app | Quick Ref |
| Logs too large | Reduce log level, check rotation | Config Guide |
| Slow performance | Check async config, reduce verbosity | Implementation |
| Not seeing logs | Verify log level in yaml | Quick Ref |
| Disk full | Check total-size-cap, increase cleanup | Config Guide |

---

## 📚 Additional Resources

### Spring Boot Logging
- https://spring.io/blog/2013/11/01/spring-boot-logging
- https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.logging

### Logback Documentation
- https://logback.qos.ch/
- https://logback.qos.ch/manual/configuration.html

### Log Pattern Guide
- https://logback.qos.ch/manual/layouts.html

---

## ✅ Verification Checklist

- [ ] application.yml has logging section
- [ ] logback-spring.xml exists
- [ ] logs/ directory created after first run
- [ ] user-service.log file created
- [ ] user-service-error.log file created
- [ ] Logs appear during application run
- [ ] File rotation working (after 10MB)
- [ ] Old logs auto-deleted (after 30 days)

---

## 🎓 Learning Path

1. **Start Here:** LOGGING_QUICK_REFERENCE.md
   - Get comfortable with basic commands
   - Understand file locations
   - Try a few queries

2. **Next:** LOGGING_IMPLEMENTATION_SUMMARY.md
   - See what was implemented
   - Understand the components
   - Review configuration

3. **Deep Dive:** LOGGING_CONFIGURATION_GUIDE.md
   - Learn detailed concepts
   - Understand patterns
   - Review best practices

4. **Reference:** LOGGING_FINAL_SUMMARY.txt
   - Quick visual reference
   - Common tasks
   - Monitoring checklist

---

## 📞 Support

### Common Questions

**Q: Where are logs stored?**
A: In `logs/` directory at project root
   - Main log: `logs/user-service.log`
   - Errors: `logs/user-service-error.log`

**Q: How do I view logs?**
A: Use `tail -f logs/user-service.log` for real-time
   Or `cat logs/user-service.log` for complete file

**Q: Can I change log levels?**
A: Yes, in `src/main/resources/application.yml`
   Update logging.level sections

**Q: What happens when log reaches 10MB?**
A: File automatically rotates and archives
   New file created automatically

**Q: How long are logs kept?**
A: 30 days by default, max 1GB total

---

## Summary

| Document | Purpose | Best For |
|----------|---------|----------|
| Quick Reference | Common commands | Quick lookup |
| Configuration Guide | Detailed explanation | Learning |
| Implementation Summary | Overview of changes | Understanding |
| Final Summary | Visual reference | Quick reference |

**Status:** ✅ All logging configured and documented

Start with **LOGGING_QUICK_REFERENCE.md** for immediate help!


