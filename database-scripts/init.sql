CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE IF NOT EXISTS insurance.customers (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(80) NOT NULL,
    last_name VARCHAR(80) NOT NULL,
    date_of_birth DATE NOT NULL,
    email VARCHAR(120),
    mobile_number VARCHAR(20),
    address VARCHAR(255),
    kyc_status VARCHAR(30),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS insurance.policies (
    id BIGSERIAL PRIMARY KEY,
    policy_number VARCHAR(80) UNIQUE NOT NULL,
    customer_id BIGINT NOT NULL,
    policy_type VARCHAR(50) NOT NULL,
    sum_insured NUMERIC(14,2) NOT NULL,
    premium_amount NUMERIC(14,2) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    policy_status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS insurance.claims (
    id BIGSERIAL PRIMARY KEY,
    claim_number VARCHAR(80) UNIQUE NOT NULL,
    policy_id BIGINT NOT NULL,
    customer_id BIGINT NOT NULL,
    claim_type VARCHAR(50) NOT NULL,
    claim_amount NUMERIC(14,2) NOT NULL,
    approved_amount NUMERIC(14,2),
    incident_date DATE NOT NULL,
    claim_status VARCHAR(50) NOT NULL,
    claim_reason VARCHAR(255),
    assigned_to VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS insurance.claim_status_history (
    id BIGSERIAL PRIMARY KEY,
    claim_id BIGINT NOT NULL,
    old_status VARCHAR(50),
    new_status VARCHAR(50) NOT NULL,
    remarks VARCHAR(255),
    updated_by VARCHAR(100),
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS insurance.audit_logs (
    id BIGSERIAL PRIMARY KEY,
    event_id VARCHAR(100),
    module_name VARCHAR(80),
    reference_id VARCHAR(100),
    action VARCHAR(100),
    performed_by VARCHAR(100),
    details TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
