-- PMFBY Crop Insurance - Sample Test Data
-- Insert this data AFTER running schema.sql

USE pmfby_db;

-- Insert sample farmers
INSERT INTO farmers (name, aadhar_number, phone_number, email, village, district, state, bank_account, ifsc_code, status)
VALUES 
('Rajesh Kumar Singh', '111122223333', '9876543210', 'rajesh@email.com', 'Nashik', 'Nashik', 'Maharashtra', '1234567890123456', 'HDFC0001234', 'ACTIVE'),
('Priya Sharma', '222233334444', '8765432109', 'priya@email.com', 'Aurangabad', 'Aurangabad', 'Maharashtra', '2345678901234567', 'ICIC0005678', 'ACTIVE'),
('Vikram Patel', '333344445555', '7654321098', 'vikram@email.com', 'Solapur', 'Solapur', 'Maharashtra', '3456789012345678', 'AXIS0009876', 'ACTIVE'),
('Deepak Sharma', '444455556666', '9543210987', 'deepak@email.com', 'Nagpur', 'Nagpur', 'Maharashtra', '4567890123456789', 'SBIN0004567', 'ACTIVE');

-- Insert sample policies
INSERT INTO policies (farmer_id, policy_number, crop_type, crop_variety, area_hectares, sum_insured, premium_amount, policy_year, start_date, end_date, status)
VALUES 
(1, 'POL-2024-001', 'Sugarcane', 'Co-97030', 2.5, 500000, 25000, 2024, '2024-01-01', '2024-12-31', 'ACTIVE'),
(1, 'POL-2024-002', 'Cotton', 'BT Cotton', 1.5, 300000, 15000, 2024, '2024-01-01', '2024-12-31', 'ACTIVE'),
(2, 'POL-2024-003', 'Wheat', 'HD2967', 3.0, 450000, 22500, 2024, '2024-01-01', '2024-06-30', 'ACTIVE'),
(2, 'POL-2024-004', 'Maize', 'Pioneer', 2.0, 300000, 15000, 2024, '2024-01-01', '2024-12-31', 'ACTIVE'),
(3, 'POL-2024-005', 'Soybean', 'JS 335', 2.0, 250000, 12500, 2024, '2024-01-01', '2024-12-31', 'ACTIVE'),
(4, 'POL-2024-006', 'Groundnut', 'TG 1', 1.5, 225000, 11250, 2024, '2024-01-01', '2024-12-31', 'ACTIVE');

-- Insert sample claims
INSERT INTO claims (policy_id, farmer_id, claim_number, claim_date, loss_type, loss_description, estimated_loss_percentage, loss_amount, status)
VALUES 
(1, 1, 'CLM-2024-001', '2024-03-15', 'DROUGHT', 'Severe drought during flowering stage caused significant damage', 75.00, 375000, 'SUBMITTED'),
(2, 1, 'CLM-2024-002', '2024-04-20', 'PEST', 'Bollworm infestation in cotton crop', 60.00, 180000, 'PENDING_ASSESSMENT'),
(3, 2, 'CLM-2024-003', '2024-02-28', 'FLOOD', 'Heavy monsoon rains caused waterlogging', 85.00, 382500, 'PENDING_ASSESSMENT'),
(4, 2, 'CLM-2024-004', '2024-05-10', 'DISEASE', 'Leaf spot disease in maize crop', 45.00, 135000, 'ASSESSED'),
(5, 3, 'CLM-2024-005', '2024-04-05', 'HAIL', 'Unexpected hailstorm damaged soybean crop', 70.00, 175000, 'SUBMITTED'),
(6, 4, 'CLM-2024-006', '2024-03-25', 'PEST', 'Aflatoxin contamination in groundnut', 50.00, 112500, 'ASSESSED');

-- Insert sample loss assessments
INSERT INTO loss_assessments (claim_id, assessor_name, assessment_date, visit_date, loss_percentage_assessed, assessment_amount, assessment_report, photos_uploaded, status)
VALUES 
(2, 'Ashok Desai', '2024-04-22', '2024-04-21', 58.00, 174000, 'Field damaged due to bollworm. Counted 45% plant damage. Recommended payout 58%', 3, 'COMPLETED'),
(3, 'Ramesh Gupta', '2024-03-05', '2024-03-02', 82.00, 369000, 'Crops submerged for 4 days causing root rot. Assessment: 82% loss', 5, 'COMPLETED'),
(4, 'Suresh Singh', '2024-05-15', '2024-05-12', 43.00, 129000, 'Leaf spot affected 40% of plants. Recommended payout 43%', 2, 'COMPLETED'),
(6, 'Mohan Patel', '2024-03-30', '2024-03-28', 48.00, 108000, 'Contamination tests positive. 48% loss recommended', 4, 'COMPLETED');

-- Insert sample claim settlements
INSERT INTO claim_settlements (claim_id, farmer_id, assessment_id, settlement_amount, approved_date, payment_date, payment_method, settlement_remarks, settlement_status)
VALUES 
(2, 1, 2, 174000, '2024-04-25', '2024-04-30', 'BANK_TRANSFER', 'Amount transferred successfully', 'PAID'),
(3, 2, 3, 369000, '2024-03-08', '2024-03-12', 'BANK_TRANSFER', 'Paid to account ending in 1234', 'PAID'),
(4, 2, 4, 129000, '2024-05-18', NULL, 'BANK_TRANSFER', 'Approved and pending payment', 'PAYMENT_INITIATED'),
(6, 4, 5, 108000, '2024-04-02', NULL, 'BANK_TRANSFER', 'Approved for payment', 'APPROVED');

-- Insert sample claim tracking
INSERT INTO claim_tracking (claim_id, event_type, event_description, event_date, days_elapsed, created_by)
VALUES 
(1, 'CLAIM_SUBMITTED', 'Claim received from farmer', '2024-03-15', 0, 'System'),
(1, 'QUEUED_FOR_ASSESSMENT', 'Claim queued for loss assessment', '2024-03-16', 1, 'System'),
(2, 'CLAIM_SUBMITTED', 'Claim received from farmer', '2024-04-20', 0, 'System'),
(2, 'ASSESSMENT_STARTED', 'Field assessment started by Ashok Desai', '2024-04-21', 1, 'Ashok Desai'),
(2, 'ASSESSMENT_COMPLETED', 'Field assessment completed. Loss 58% assessed', '2024-04-22', 2, 'Ashok Desai'),
(2, 'APPROVED_FOR_SETTLEMENT', 'Claim approved for settlement', '2024-04-25', 5, 'Admin'),
(2, 'PAYMENT_PROCESSED', 'Amount ₹174,000 transferred to account', '2024-04-30', 10, 'Finance'),
(3, 'CLAIM_SUBMITTED', 'Claim received from farmer', '2024-02-28', 0, 'System'),
(3, 'ASSESSMENT_COMPLETED', 'Field assessment completed. Loss 82% assessed', '2024-03-05', 6, 'Ramesh Gupta'),
(3, 'PAYMENT_PROCESSED', 'Amount ₹369,000 transferred to account', '2024-03-12', 12, 'Finance');

-- Verify the data
SELECT 'Farmers' as table_name, COUNT(*) as row_count FROM farmers
UNION
SELECT 'Policies', COUNT(*) FROM policies
UNION
SELECT 'Claims', COUNT(*) FROM claims
UNION
SELECT 'Loss Assessments', COUNT(*) FROM loss_assessments
UNION
SELECT 'Settlements', COUNT(*) FROM claim_settlements
UNION
SELECT 'Tracking', COUNT(*) FROM claim_tracking;

-- Display summary
SELECT 
    COUNT(DISTINCT c.claim_id) as total_claims,
    SUM(CASE WHEN c.status = 'PAID' THEN 1 ELSE 0 END) as paid_claims,
    SUM(CASE WHEN c.status IN ('SUBMITTED', 'PENDING_ASSESSMENT') THEN 1 ELSE 0 END) as pending_claims,
    SUM(c.loss_amount) as total_loss_amount,
    SUM(CASE WHEN cs.settlement_status = 'PAID' THEN cs.settlement_amount ELSE 0 END) as total_paid_amount
FROM claims c
LEFT JOIN claim_settlements cs ON c.claim_id = cs.claim_id;
