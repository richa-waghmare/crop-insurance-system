# Dockerfile for PMFBY Crop Insurance System
FROM tomcat:9.0-jdk11-openjdk

LABEL maintainer="PMFBY Development Team"
LABEL description="PMFBY Crop Insurance Claims Management System"

# Set environment variables
ENV CATALINA_HOME=/usr/local/tomcat
ENV PATH=$CATALINA_HOME/bin:$PATH

# Install MySQL client (for initialization)
RUN apt-get update && apt-get install -y mysql-client && rm -rf /var/lib/apt/lists/*

# Copy WAR file to Tomcat webapps
COPY target/crop-insurance.war $CATALINA_HOME/webapps/

# Create directories for uploads and logs
RUN mkdir -p /var/uploads/pmfby /var/logs/pmfby && \
    chmod 755 /var/uploads/pmfby /var/logs/pmfby

# Expose port
EXPOSE 8080

# Set working directory
WORKDIR $CATALINA_HOME

# Health check
HEALTHCHECK --interval=30s --timeout=10s --start-period=5s --retries=3 \
    CMD curl -f http://localhost:8080/crop-insurance/index.html || exit 1

# Start Tomcat
CMD ["catalina.sh", "run"]
