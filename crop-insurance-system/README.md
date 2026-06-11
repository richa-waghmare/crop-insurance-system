# PMFBY Crop Insurance Claims Management System

## Project Overview

A Java-based web application designed to accelerate the settlement of crop insurance claims under India's flagship PMFBY (Pradhan Mantri Fasal Bima Yojana) scheme. The system addresses the critical issue of delayed claim settlements by providing a transparent, efficient digital platform for farmers to submit claims and track their status in real-time.

### Problem Statement
- Farmers in India often wait 3-14 months to receive insurance payouts
- Manual loss assessments and opaque processes create delays
- Long delays defeat the purpose of insurance and hurt farmer cashflow

### Solution
A web-based solution that:
- Streamlines claim submission process
- Provides real-time claim tracking
- Enables quick loss assessments
- Facilitates faster settlements
- Offers transparency in the entire process

---

## Technology Stack

- **Backend**: Java 11+ with Servlets
- **Database**: MySQL 8.0+
- **Frontend**: HTML5, CSS3, JavaScript (Vanilla)
- **Build Tool**: Maven 3.6+
- **Server**: Apache Tomcat 9.0+
- **Additional Libraries**:
  - MySQL Connector/J 8.0.33
  - Gson 2.10.1 (JSON Processing)
  - SLF4J 2.0.7 (Logging)

---

## Project Structure

```
crop-insurance-system/
├── pom.xml                                 # Maven configuration
├── README.md                               # This file
├── database/
│   └── schema.sql                         # Database schema
├── src/
│   └── main/
│       ├── java/com/pmfby/
│       │   ├── controller/
│       │   │   └── ClaimServlet.java      # Main claim handling servlet
│       │   ├── model/
│       │   │   ├── Farmer.java            # Farmer entity
│       │   │   ├── Claim.java             # Claim entity
│       │   │   ├── LossAssessment.java    # Assessment entity
│       │   │   └── ClaimSettlement.java   # Settlement entity
│       │   ├── dao/
│       │   │   └── ClaimDAO.java          # Database access layer
│       │   └── util/
│       │       └── DatabaseConnection.java # DB connection utility
│       ├── resources/
│       │   └── (Configuration files)
│       └── webapp/
│           ├── index.html                 # Main HTML page
│           ├── css/
│           │   └── style.css              # Main stylesheet
│           └── js/
│               └── app.js                 # Main application script
└── .gitignore
```

---

## Prerequisites

### System Requirements
- **OS**: Windows, Linux, or macOS
- **Java**: JDK 11 or higher
- **Maven**: 3.6.0 or higher
- **MySQL**: 8.0 or higher
- **Browser**: Modern browser (Chrome, Firefox, Safari, Edge)

### Installation Verification

Verify your installations:
```bash
java -version
mvn -version
mysql --version
```

---

## Step-by-Step Installation & Setup

### Step 1: Clone or Extract the Project

```bash
# Extract the zip file
unzip crop-insurance-system.zip
cd crop-insurance-system
```

### Step 2: Setup MySQL Database

1. **Start MySQL Server**
   ```bash
   # On Windows
   net start MySQL80
   
   # On Linux/Mac
   sudo service mysql start
   # or
   brew services start mysql
   ```

2. **Create Database and Tables**
   ```bash
   # Login to MySQL
   mysql -u root -p
   
   # Enter your root password when prompted
   # Then execute the schema file
   source database/schema.sql;
   
   # Verify
   USE pmfby_db;
   SHOW TABLES;
   EXIT;
   ```

3. **Update Database Credentials**
   
   Edit `src/main/java/com/pmfby/util/DatabaseConnection.java`:
   ```java
   private static final String DB_URL = "jdbc:mysql://localhost:3306/pmfby_db";
   private static final String DB_USER = "root";
   private static final String DB_PASSWORD = "root"; // Change to your MySQL password
   ```

### Step 3: Build the Project

```bash
# Navigate to project directory
cd crop-insurance-system

# Clean and build with Maven
mvn clean package

# Output: crop-insurance.war in target/ directory
```

### Step 4: Setup Apache Tomcat

1. **Download Tomcat 9.0+** from https://tomcat.apache.org/

2. **Extract Tomcat**
   ```bash
   # Extract to a convenient location
   # e.g., C:\apache-tomcat-9.0 (Windows)
   # e.g., /opt/tomcat (Linux)
   ```

3. **Deploy WAR File**
   ```bash
   # Copy the WAR file
   cp target/crop-insurance.war TOMCAT_HOME/webapps/
   
   # Or on Windows
   copy target\crop-insurance.war TOMCAT_HOME\webapps\
   ```

4. **Start Tomcat**
   ```bash
   # On Linux/Mac
   TOMCAT_HOME/bin/startup.sh
   
   # On Windows
   TOMCAT_HOME\bin\startup.bat
   ```

   Tomcat will automatically extract and deploy the WAR file.

### Step 5: Access the Application

Open your browser and navigate to:
```
http://localhost:8080/crop-insurance
```

You should see the PMFBY Crop Insurance Claims Management System home page.

---

## Database Schema Overview

### Tables

1. **farmers** - Stores farmer information
   - farmer_id (PK)
   - name, aadhar_number, phone_number
   - village, district, state
   - bank_account, ifsc_code

2. **policies** - Insurance policies
   - policy_id (PK)
   - farmer_id (FK)
   - policy_number, crop_type, area_hectares
   - sum_insured, premium_amount
   - policy_year, start_date, end_date

3. **claims** - Crop insurance claims
   - claim_id (PK)
   - policy_id, farmer_id (FK)
   - claim_number, claim_date
   - loss_type, loss_description
   - estimated_loss_percentage, loss_amount
   - status (SUBMITTED, PENDING_ASSESSMENT, ASSESSED, APPROVED, REJECTED, PAID)

4. **loss_assessments** - Loss assessment details
   - assessment_id (PK)
   - claim_id (FK)
   - assessor_name, assessment_date, visit_date
   - loss_percentage_assessed, assessment_amount
   - assessment_report, photos_uploaded

5. **claim_settlements** - Settlement information
   - settlement_id (PK)
   - claim_id, farmer_id, assessment_id (FK)
   - settlement_amount, approved_date, payment_date
   - payment_method, settlement_remarks
   - settlement_status

6. **claim_tracking** - Timeline tracking
   - tracking_id (PK)
   - claim_id (FK)
   - event_type, event_description, event_date

---

## Application Features

### 1. Dashboard
- Overview of total claims submitted
- Count of paid vs. pending claims
- Average processing time
- Total payout amount

### 2. Submit Claim
- Farmers can submit new claims
- Select loss type (Drought, Flood, Hail, Pest, etc.)
- Upload loss description and estimated loss percentage
- Real-time validation and confirmation

### 3. Track Claim
- Search claims by farmer ID
- View claim status in real-time
- See claim history and timeline
- Status tracking from submission to payment

### 4. Loss Assessments
- View pending claims for assessment
- Assign assessors
- Record assessed loss percentage
- Upload assessment reports and photos

### 5. Claim Settlements
- Approve assessed claims
- Process payment authorizations
- Track settlement status
- Generate settlement reports

### 6. Analytics
- System performance metrics
- Claim processing statistics
- Settlement trends
- Average processing days

---

## API Endpoints

### Claim Operations

#### Submit a Claim
```
POST /api/claim
Parameters:
  - action=submitClaim
  - farmerId (int)
  - policyId (int)
  - lossType (string)
  - description (string)
  - estimatedLoss (decimal)

Response:
  {
    "success": true,
    "claimId": 1,
    "message": "Claim submitted successfully"
  }
```

#### Get Pending Claims
```
GET /api/claims?action=pending

Response:
  [
    {
      "claimId": 1,
      "claimNumber": "CLM-1234567890",
      "farmerId": 1,
      "lossType": "DROUGHT",
      "status": "SUBMITTED",
      ...
    }
  ]
```

#### Get Claims by Farmer
```
GET /api/claims?action=byFarmer&farmerId=1

Response:
  [
    {
      "claimId": 1,
      ...
    }
  ]
```

#### Get Claim Statistics
```
GET /api/claim-stats?action=statistics

Response:
  {
    "totalClaims": 100,
    "paidClaims": 75,
    "pendingClaims": 20,
    "rejectedClaims": 5,
    "totalLossAmount": 5000000,
    "totalPaidAmount": 3750000
  }
```

#### Update Claim Status
```
POST /api/claim
Parameters:
  - action=updateStatus
  - claimId (int)
  - status (string)

Response:
  {
    "success": true,
    "message": "Status updated successfully"
  }
```

---

## Testing the Application

### Sample Test Data

You can manually insert test data into the database:

```sql
-- Insert test farmer
INSERT INTO farmers (name, aadhar_number, phone_number, village, district, state, bank_account, ifsc_code)
VALUES ('Rajesh Kumar', '123456789012', '9876543210', 'Nashik', 'Nashik', 'Maharashtra', '1234567890', 'HDFC0001234');

-- Insert test policy
INSERT INTO policies (farmer_id, policy_number, crop_type, area_hectares, sum_insured, premium_amount, policy_year, start_date, end_date)
VALUES (1, 'POL-2024-001', 'Sugarcane', 2.5, 500000, 25000, 2024, '2024-01-01', '2024-12-31');

-- Insert test claim
INSERT INTO claims (policy_id, farmer_id, claim_number, claim_date, loss_type, loss_description, estimated_loss_percentage, loss_amount, status)
VALUES (1, 1, 'CLM-001', NOW(), 'DROUGHT', 'Severe drought caused 80% crop loss', 80, 400000, 'SUBMITTED');
```

### Manual Testing Workflow

1. **Visit Dashboard**: http://localhost:8080/crop-insurance
2. **Submit Claim**: 
   - Click "Submit Claim"
   - Enter Farmer ID: 1
   - Enter Policy ID: 1
   - Select Loss Type: Drought
   - Enter Loss Description
   - Enter Estimated Loss: 80
   - Click Submit
3. **Track Claim**:
   - Click "Track Claim"
   - Enter Farmer ID: 1
   - View submitted claims
4. **View Analytics**:
   - Click "Analytics"
   - See system performance metrics

---

## Troubleshooting

### Issue: "Connection refused" error

**Solution**:
```bash
# Check if MySQL is running
mysql -u root -p

# If error, start MySQL:
# On Linux
sudo service mysql start

# On Windows
net start MySQL80

# On Mac
brew services start mysql
```

### Issue: Database connection fails

**Solution**:
1. Verify credentials in `DatabaseConnection.java`
2. Check MySQL password is correct
3. Ensure database `pmfby_db` exists:
   ```sql
   SHOW DATABASES;
   ```

### Issue: Tomcat won't start

**Solution**:
1. Check port 8080 is not in use:
   ```bash
   # On Windows
   netstat -ano | findstr :8080
   
   # On Linux/Mac
   lsof -i :8080
   ```
2. Change port in `TOMCAT_HOME/conf/server.xml` if needed
3. Check Tomcat logs in `TOMCAT_HOME/logs/`

### Issue: WAR file not deploying

**Solution**:
1. Ensure WAR file is in correct location: `TOMCAT_HOME/webapps/`
2. Check Tomcat logs for errors
3. Ensure proper permissions on webapps directory
4. Restart Tomcat after placing WAR file

---

## Performance Optimization Tips

1. **Database Indexing**: Already configured for common queries
2. **Connection Pooling**: Consider adding HikariCP for production
3. **Caching**: Implement caching for frequently accessed data
4. **Compression**: Enable gzip compression in Tomcat
5. **Load Balancing**: Use load balancer for multiple instances

---

## Security Recommendations

1. **Input Validation**: All inputs are validated on both frontend and backend
2. **SQL Injection Prevention**: Use PreparedStatements (already implemented)
3. **Change Default Passwords**: Modify MySQL root password
4. **HTTPS**: Enable SSL/TLS in production
5. **Authentication**: Implement user authentication (future enhancement)
6. **Authorization**: Implement role-based access control

---

## Future Enhancements

1. **User Authentication**: Login system for farmers and officials
2. **Document Upload**: Support for uploading photos and documents
3. **SMS Notifications**: Send SMS updates to farmers
4. **Email Integration**: Send claim status emails
5. **Mobile App**: Native mobile application
6. **Advanced Analytics**: Dashboard with charts and graphs
7. **Payment Gateway Integration**: Online payment processing
8. **Blockchain**: For claim immutability and transparency

---

## Development Guidelines

### Adding New Features

1. **Create Model**: Add entity class in `model/` package
2. **Create DAO**: Add data access object in `dao/` package
3. **Create Servlet**: Add servlet controller in `controller/` package
4. **Create UI**: Add HTML/CSS/JS in `webapp/` directory
5. **Test**: Test all endpoints and UI

### Code Structure

- Follow Java naming conventions (camelCase for variables/methods)
- Use meaningful variable and method names
- Add comments for complex logic
- Keep methods focused on single responsibility

---

## Building for Production

1. **Optimize Tomcat Settings**:
   ```xml
   <!-- In TOMCAT_HOME/conf/server.xml -->
   <Connector port="8080" maxThreads="500" minSpareThreads="50"/>
   ```

2. **Database Optimization**:
   - Create appropriate indexes
   - Enable query cache
   - Configure connection pooling

3. **Security**:
   - Enable HTTPS/SSL
   - Set secure cookies
   - Implement authentication and authorization

4. **Monitoring**:
   - Setup logging
   - Monitor database performance
   - Track application metrics

---

## Support & Documentation

- **Database Schema**: See `database/schema.sql`
- **API Documentation**: See API Endpoints section
- **Code Documentation**: Comments in source files

---

## License

This project is created for educational and demonstration purposes.

---

## Contact & Contribution

For issues, enhancements, or contributions, please contact the development team.

---

## Glossary

- **PMFBY**: Pradhan Mantri Fasal Bima Yojana (PM Crop Insurance Scheme)
- **Claim**: Application for insurance payout after crop loss
- **Assessment**: Professional evaluation of crop loss
- **Settlement**: Final approval and payment of claim
- **Policy**: Insurance contract for specified crop and period

---

## Quick Reference

| Component | Location | Purpose |
|-----------|----------|---------|
| Database Setup | `database/schema.sql` | Database schema |
| Backend Logic | `src/main/java/com/pmfby/` | Business logic |
| Frontend UI | `src/main/webapp/` | User interface |
| Styling | `src/main/webapp/css/style.css` | CSS styling |
| Scripts | `src/main/webapp/js/app.js` | Frontend logic |
| Configuration | `pom.xml` | Maven configuration |

---

**Version**: 1.0.0  
**Last Updated**: 2024  
**Status**: Ready for Development & Testing
