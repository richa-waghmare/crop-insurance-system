-- PMFBY Crop Insurance Claims Database Schema
-- Create database
CREATE DATABASE IF NOT EXISTS pmfby_db;
USE pmfby_db;

-- Farmers table
CREATE TABLE farmers (
    farmer_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    aadhar_number VARCHAR(12) UNIQUE NOT NULL,
    phone_number VARCHAR(10) NOT NULL,
    email VARCHAR(100),
    village VARCHAR(100) NOT NULL,
    district VARCHAR(100) NOT NULL,
    state VARCHAR(50) NOT NULL,
    bank_account VARCHAR(20),
    ifsc_code VARCHAR(11),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ACTIVE', 'INACTIVE') DEFAULT 'ACTIVE'
);

-- Policies table
CREATE TABLE policies (
    policy_id INT PRIMARY KEY AUTO_INCREMENT,
    farmer_id INT NOT NULL,
    policy_number VARCHAR(50) UNIQUE NOT NULL,
    crop_type VARCHAR(100) NOT NULL,
    crop_variety VARCHAR(100),
    area_hectares DECIMAL(10, 2) NOT NULL,
    sum_insured DECIMAL(15, 2) NOT NULL,
    premium_amount DECIMAL(15, 2) NOT NULL,
    policy_year INT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ACTIVE', 'EXPIRED', 'CLOSED') DEFAULT 'ACTIVE',
    FOREIGN KEY (farmer_id) REFERENCES farmers(farmer_id),
    INDEX idx_farmer (farmer_id),
    INDEX idx_year (policy_year)
);

-- Claims table
CREATE TABLE claims (
    claim_id INT PRIMARY KEY AUTO_INCREMENT,
    policy_id INT NOT NULL,
    farmer_id INT NOT NULL,
    claim_number VARCHAR(50) UNIQUE NOT NULL,
    claim_date DATE NOT NULL,
    loss_type ENUM('DROUGHT', 'FLOOD', 'HAIL', 'PEST', 'DISEASE', 'FIRE', 'OTHER') NOT NULL,
    loss_description TEXT,
    estimated_loss_percentage DECIMAL(5, 2),
    loss_amount DECIMAL(15, 2),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('SUBMITTED', 'PENDING_ASSESSMENT', 'ASSESSED', 'APPROVED', 'REJECTED', 'PAID') DEFAULT 'SUBMITTED',
    INDEX idx_farmer (farmer_id),
    INDEX idx_policy (policy_id),
    INDEX idx_status (status),
    FOREIGN KEY (policy_id) REFERENCES policies(policy_id),
    FOREIGN KEY (farmer_id) REFERENCES farmers(farmer_id)
);

-- Loss Assessment table
CREATE TABLE loss_assessments (
    assessment_id INT PRIMARY KEY AUTO_INCREMENT,
    claim_id INT NOT NULL,
    assessor_name VARCHAR(100) NOT NULL,
    assessment_date DATE NOT NULL,
    visit_date DATE,
    loss_percentage_assessed DECIMAL(5, 2) NOT NULL,
    assessment_amount DECIMAL(15, 2) NOT NULL,
    assessment_report TEXT,
    photos_uploaded INT DEFAULT 0,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('PENDING', 'IN_PROGRESS', 'COMPLETED', 'REVIEWED') DEFAULT 'PENDING',
    FOREIGN KEY (claim_id) REFERENCES claims(claim_id),
    INDEX idx_claim (claim_id),
    INDEX idx_status (status)
);

-- Claim Settlement table
CREATE TABLE claim_settlements (
    settlement_id INT PRIMARY KEY AUTO_INCREMENT,
    claim_id INT NOT NULL,
    farmer_id INT NOT NULL,
    assessment_id INT NOT NULL,
    settlement_amount DECIMAL(15, 2) NOT NULL,
    approved_date DATE,
    payment_date DATE,
    payment_method ENUM('BANK_TRANSFER', 'CHECK', 'CASH') DEFAULT 'BANK_TRANSFER',
    settlement_remarks TEXT,
    settlement_status ENUM('APPROVED', 'PAYMENT_INITIATED', 'PAID', 'REJECTED') DEFAULT 'APPROVED',
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (claim_id) REFERENCES claims(claim_id),
    FOREIGN KEY (farmer_id) REFERENCES farmers(farmer_id),
    FOREIGN KEY (assessment_id) REFERENCES loss_assessments(assessment_id),
    INDEX idx_farmer (farmer_id),
    INDEX idx_status (settlement_status)
);

-- Tracking/Timeline table
CREATE TABLE claim_tracking (
    tracking_id INT PRIMARY KEY AUTO_INCREMENT,
    claim_id INT NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    event_description TEXT,
    event_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    days_elapsed INT,
    created_by VARCHAR(100),
    FOREIGN KEY (claim_id) REFERENCES claims(claim_id),
    INDEX idx_claim (claim_id)
);

-- Create indexes for performance
CREATE INDEX idx_claims_status_date ON claims(status, created_date);
CREATE INDEX idx_settlements_date ON claim_settlements(created_date);
CREATE INDEX idx_farmers_state_district ON farmers(state, district);
