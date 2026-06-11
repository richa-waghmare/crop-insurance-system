# Production Deployment Guide

## Pre-Deployment Checklist

- [ ] All tests passed
- [ ] Code reviewed
- [ ] Database backups configured
- [ ] SSL/TLS certificates obtained
- [ ] Email service configured
- [ ] SMS service configured (if applicable)
- [ ] Monitoring tools setup
- [ ] Logging aggregation configured
- [ ] Performance tested with load

## Deployment Environments

### Development
- URL: http://localhost:8080/crop-insurance
- Database: pmfby_db (local)
- Auto-reload: Enabled

### Staging
- URL: https://staging.pmfby.example.com
- Database: pmfby_staging
- SSL: Enabled
- Monitoring: Enabled

### Production
- URL: https://pmfby.example.com
- Database: pmfby_prod (with replication)
- SSL: Enabled
- Monitoring: Full
- Backup: Daily

---

## Deployment Methods

### Method 1: Traditional Deployment (Tomcat)

1. **Build the Project**
   ```bash
   mvn clean package -Pproduction
   ```

2. **Stop Tomcat**
   ```bash
   $CATALINA_HOME/bin/shutdown.sh
   ```

3. **Backup Current WAR**
   ```bash
   cp $CATALINA_HOME/webapps/crop-insurance.war \
      $CATALINA_HOME/webapps/crop-insurance.war.backup
   ```

4. **Deploy New WAR**
   ```bash
   cp target/crop-insurance.war $CATALINA_HOME/webapps/
   ```

5. **Start Tomcat**
   ```bash
   $CATALINA_HOME/bin/startup.sh
   ```

6. **Verify Deployment**
   ```bash
   curl -i https://yourdomain.com/crop-insurance
   ```

### Method 2: Docker Deployment

1. **Build Docker Image**
   ```bash
   docker build -t pmfby/crop-insurance:1.0.0 .
   ```

2. **Start with Docker Compose**
   ```bash
   docker-compose up -d
   ```

3. **Check Status**
   ```bash
   docker-compose ps
   docker-compose logs -f tomcat
   ```

4. **Update Database**
   ```bash
   docker-compose exec mysql mysql -u root -p pmfby_db < database/schema.sql
   ```

### Method 3: Kubernetes Deployment

1. **Create Namespace**
   ```bash
   kubectl create namespace pmfby
   ```

2. **Create ConfigMap**
   ```bash
   kubectl create configmap pmfby-config --from-file=config.properties
   ```

3. **Create Secrets**
   ```bash
   kubectl create secret generic db-credentials \
     --from-literal=username=root \
     --from-literal=password=your-password
   ```

4. **Deploy Application**
   ```bash
   kubectl apply -f k8s-deployment.yaml
   ```

---

## Database Migration

### Backup Before Migration
```sql
-- Full backup
mysqldump -u root -p pmfby_db > pmfby_db_backup.sql

-- Backup specific table
mysqldump -u root -p pmfby_db claims > claims_backup.sql
```

### Schema Update
```bash
# Review changes
git diff database/schema.sql

# Apply changes
mysql -u root -p pmfby_db < database/schema.sql
```

### Data Migration
```bash
# If migrations needed
mysql -u root -p pmfby_db < database/migrations/001-initial.sql
```

---

## Performance Tuning

### Database Optimization
```sql
-- Add indexes for frequently queried columns
CREATE INDEX idx_claims_farmer_status ON claims(farmer_id, status);
CREATE INDEX idx_settlements_date ON claim_settlements(created_date);

-- Analyze query performance
EXPLAIN SELECT * FROM claims WHERE farmer_id = 1 AND status = 'PENDING';
```

### Tomcat Configuration
```xml
<!-- In CATALINA_HOME/conf/server.xml -->
<Connector 
    port="8080"
    protocol="HTTP/1.1"
    connectionTimeout="20000"
    maxThreads="500"
    minSpareThreads="50"
    maxConnections="10000"
    acceptCount="100"
    redirectPort="8443"
/>
```

### Connection Pool Configuration
```properties
# Add HikariCP to pom.xml and configure:
hikari.maximum-pool-size=20
hikari.minimum-idle=5
hikari.connection-timeout=30000
hikari.idle-timeout=600000
hikari.max-lifetime=1800000
```

---

## Monitoring & Logging

### Application Logs
```bash
# View logs
tail -f $CATALINA_HOME/logs/catalina.out

# Filter by error
grep ERROR $CATALINA_HOME/logs/catalina.out
```

### Database Monitoring
```sql
-- Check active connections
SHOW PROCESSLIST;

-- Check slow queries
SHOW VARIABLES LIKE 'slow_query_log';
```

### Health Checks
```bash
# Application health
curl http://localhost:8080/crop-insurance/health

# Database connection
mysql -u root -p -e "SELECT 1"
```

---

## Security Configuration

### SSL/TLS Setup
1. Obtain SSL certificate
2. Import into Tomcat keystore
3. Configure in server.xml
4. Redirect HTTP to HTTPS

```xml
<Connector port="8443" protocol="org.apache.coyote.http11.Http11NioProtocol"
    maxThreads="150" SSLEnabled="true">
    <SSLHostConfig>
        <Certificate certificateKeystoreFile="..." 
            certificateKeystorePassword="..." 
            type="RSA" />
    </SSLHostConfig>
</Connector>
```

### Database Security
```sql
-- Create database user (not root)
CREATE USER 'pmfby_user'@'localhost' IDENTIFIED BY 'strong_password';
GRANT ALL PRIVILEGES ON pmfby_db.* TO 'pmfby_user'@'localhost';
FLUSH PRIVILEGES;
```

### Application Security
- Update database credentials in production
- Enable CORS only for trusted domains
- Implement rate limiting
- Enable security headers

---

## Rollback Procedure

### Quick Rollback
```bash
# Stop Tomcat
$CATALINA_HOME/bin/shutdown.sh

# Restore backup
cp $CATALINA_HOME/webapps/crop-insurance.war.backup \
   $CATALINA_HOME/webapps/crop-insurance.war

# Start Tomcat
$CATALINA_HOME/bin/startup.sh

# Verify
curl http://localhost:8080/crop-insurance
```

### Database Rollback
```bash
# Restore from backup
mysql -u root -p pmfby_db < pmfby_db_backup.sql

# Verify
mysql -u root -p pmfby_db -e "SELECT COUNT(*) FROM claims;"
```

---

## Disaster Recovery

### Backup Strategy
- Daily automated backups
- Weekly full backups
- Monthly archive to cloud storage
- Test restores quarterly

### Recovery Steps
1. Restore latest database backup
2. Deploy previous working WAR
3. Verify application health
4. Notify users of downtime
5. Perform post-incident analysis

---

## Monitoring Tools Integration

### Prometheus Monitoring
```yaml
# Add Micrometer to pom.xml for metrics export
# Configure metrics endpoint in application
```

### ELK Stack Integration
```bash
# Logstash configuration for Tomcat logs
# Elasticsearch for log storage
# Kibana for visualization
```

### NewRelic Integration
```properties
# Add NewRelic agent
newrelic.config.file=newrelic.yml
```

---

## Post-Deployment

1. **Verify Application**
   - Check all pages load correctly
   - Test claim submission
   - Verify database connectivity

2. **Monitor Metrics**
   - Response times
   - Error rates
   - User sessions

3. **User Notification**
   - Announce new features
   - Provide documentation
   - Setup support channel

4. **Documentation Update**
   - Update deployment notes
   - Document known issues
   - Update runbooks

---

## Support & Troubleshooting

### Common Issues

| Issue | Solution |
|-------|----------|
| 503 Service Unavailable | Check Tomcat/database status |
| Slow response | Check database queries and indexes |
| Memory leak | Check Tomcat heap settings |
| Connection timeout | Increase connection pool size |

### Emergency Contacts
- DevOps Lead: [contact]
- Database Admin: [contact]
- Application Owner: [contact]

---

**Last Updated**: 2024
**Version**: 1.0.0
