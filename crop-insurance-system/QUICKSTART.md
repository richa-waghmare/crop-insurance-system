# Quick Start Guide - PMFBY Crop Insurance System

## 5-Minute Setup

### Prerequisites Check
```bash
java -version          # Should be Java 11+
mvn -version          # Should be Maven 3.6+
mysql --version       # Should be MySQL 8.0+
```

### Step 1: Database Setup (2 minutes)
```bash
# Start MySQL
mysql -u root -p

# Paste and execute:
source database/schema.sql;

# Verify
USE pmfby_db;
SHOW TABLES;
EXIT;
```

### Step 2: Build Project (2 minutes)
```bash
mvn clean package

# Should see BUILD SUCCESS
# Output: target/crop-insurance.war
```

### Step 3: Deploy & Run (1 minute)
```bash
# Copy WAR to Tomcat
cp target/crop-insurance.war /path/to/tomcat/webapps/

# Start Tomcat
/path/to/tomcat/bin/startup.sh

# Access in browser
http://localhost:8080/crop-insurance
```

---

## Troubleshooting

| Problem | Solution |
|---------|----------|
| MySQL connection error | Check credentials in DatabaseConnection.java |
| Port 8080 already in use | Change port in tomcat/conf/server.xml |
| WAR not deploying | Restart Tomcat, check logs in tomcat/logs/ |
| Database not found | Run schema.sql: `source database/schema.sql;` |

---

## Testing the System

1. **Dashboard**: See statistics at home page
2. **Submit Claim**: Enter Farmer ID=1, Policy ID=1, select loss type, submit
3. **Track Claim**: Enter Farmer ID=1 to see submitted claims
4. **Analytics**: View performance metrics

---

## Key Files

| File | Purpose |
|------|---------|
| `database/schema.sql` | Database tables setup |
| `pom.xml` | Maven dependencies |
| `src/main/java/com/pmfby/controller/ClaimServlet.java` | API endpoints |
| `src/main/webapp/index.html` | Frontend |
| `src/main/webapp/css/style.css` | Styling |
| `src/main/webapp/js/app.js` | JavaScript logic |

---

## Default URLs

- **Application**: http://localhost:8080/crop-insurance
- **Dashboard**: http://localhost:8080/crop-insurance/index.html

---

For detailed setup, see **README.md**
