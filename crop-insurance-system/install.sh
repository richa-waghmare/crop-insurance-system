#!/bin/bash

# PMFBY Crop Insurance - Installation Script for Linux/Mac
# This script automates the setup process

set -e

echo "================================"
echo "PMFBY Crop Insurance Setup"
echo "================================"
echo ""

# Color codes
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Check prerequisites
echo -e "${YELLOW}Checking prerequisites...${NC}"

# Check Java
if command -v java &> /dev/null; then
    JAVA_VERSION=$(java -version 2>&1 | grep version | head -1)
    echo -e "${GREEN}✓ Java found: $JAVA_VERSION${NC}"
else
    echo -e "${RED}✗ Java not found. Please install Java 11+${NC}"
    exit 1
fi

# Check Maven
if command -v mvn &> /dev/null; then
    MVN_VERSION=$(mvn -version | head -1)
    echo -e "${GREEN}✓ Maven found: $MVN_VERSION${NC}"
else
    echo -e "${RED}✗ Maven not found. Please install Maven 3.6+${NC}"
    exit 1
fi

# Check MySQL
if command -v mysql &> /dev/null; then
    MYSQL_VERSION=$(mysql --version)
    echo -e "${GREEN}✓ MySQL found: $MYSQL_VERSION${NC}"
else
    echo -e "${RED}✗ MySQL not found. Please install MySQL 8.0+${NC}"
    exit 1
fi

echo ""
echo -e "${YELLOW}Step 1: Building project...${NC}"
mvn clean package

if [ -f "target/crop-insurance.war" ]; then
    echo -e "${GREEN}✓ Build successful: target/crop-insurance.war${NC}"
else
    echo -e "${RED}✗ Build failed${NC}"
    exit 1
fi

echo ""
echo -e "${YELLOW}Step 2: Database setup...${NC}"

# Get MySQL credentials
read -p "MySQL root password: " -s MYSQL_PASS
echo ""

# Create database
mysql -u root -p"$MYSQL_PASS" < database/schema.sql

if [ $? -eq 0 ]; then
    echo -e "${GREEN}✓ Database schema created${NC}"
else
    echo -e "${RED}✗ Database creation failed${NC}"
    exit 1
fi

echo ""
echo -e "${YELLOW}Step 3: Optional - Load sample data...${NC}"
read -p "Load sample data? (y/n) " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    mysql -u root -p"$MYSQL_PASS" < database/sample-data.sql
    echo -e "${GREEN}✓ Sample data loaded${NC}"
fi

echo ""
echo -e "${YELLOW}Step 4: Deployment${NC}"

# Find Tomcat
if [ -z "$CATALINA_HOME" ]; then
    echo "CATALINA_HOME not set. Please specify Tomcat path:"
    read CATALINA_HOME
fi

if [ ! -d "$CATALINA_HOME" ]; then
    echo -e "${RED}✗ Tomcat directory not found: $CATALINA_HOME${NC}"
    exit 1
fi

# Copy WAR file
cp target/crop-insurance.war "$CATALINA_HOME/webapps/"
echo -e "${GREEN}✓ WAR file copied to Tomcat${NC}"

echo ""
echo -e "${GREEN}================================${NC}"
echo -e "${GREEN}Installation Complete!${NC}"
echo -e "${GREEN}================================${NC}"
echo ""
echo "Next steps:"
echo "1. Start Tomcat: $CATALINA_HOME/bin/startup.sh"
echo "2. Open browser: http://localhost:8080/crop-insurance"
echo "3. See README.md for detailed documentation"
echo ""
