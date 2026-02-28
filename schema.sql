CREATE DATABASE IF NOT EXISTS dsr_db;
USE dsr_db;

-- --------------------------------------------------------
-- Table: locations
-- Defines districts, ranges, and police stations hierarchical
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS locations (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    type ENUM('CITY', 'DISTRICT', 'RANGE', 'STATION') NOT NULL,
    parent_id INT DEFAULT NULL,
    FOREIGN KEY (parent_id) REFERENCES locations(id) ON DELETE SET NULL
);

-- --------------------------------------------------------
-- Table: users
-- Defines user authentication and access levels
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    role ENUM('DGP', 'CRB', 'JCOP', 'ADDL_COP', 'DCP', 'ACP', 'PS') NOT NULL,
    location_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (location_id) REFERENCES locations(id) ON DELETE SET NULL
);

-- --------------------------------------------------------
-- Table: dsr_cases
-- Core case table for Law&Order, Crime, Missing, and Disposal
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS dsr_cases (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    case_number VARCHAR(100) UNIQUE NOT NULL, -- Format: PSCODE-YEAR-SEQ
    category ENUM('LAW_AND_ORDER', 'CRIME', 'MISSING_PERSON', 'DISPOSAL') NOT NULL,
    station_id INT NOT NULL,
    user_id BIGINT NOT NULL,
    report_date DATE NOT NULL,
    gist TEXT NOT NULL,
    status VARCHAR(50) DEFAULT 'SUBMITTED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (station_id) REFERENCES locations(id),
    FOREIGN KEY (user_id) REFERENCES users(id)
);

-- --------------------------------------------------------
-- Table: persons
-- Multi-purpose for Complainants, Accused, Missing Persons
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS persons (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dsr_case_id BIGINT NOT NULL,
    person_type ENUM('COMPLAINANT', 'ACCUSED', 'ARRESTED', 'MISSING') NOT NULL,
    name VARCHAR(150) NOT NULL,
    age INT,
    gender ENUM('MALE', 'FEMALE', 'OTHER'),
    address TEXT,
    photo_url VARCHAR(255),
    FOREIGN KEY (dsr_case_id) REFERENCES dsr_cases(id) ON DELETE CASCADE
);

-- --------------------------------------------------------
-- Table: properties
-- Stolen/Recovered properties
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS properties (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dsr_case_id BIGINT NOT NULL,
    description TEXT NOT NULL,
    estimated_value DECIMAL(15, 2),
    status ENUM('STOLEN', 'RECOVERED', 'SEIZED') NOT NULL,
    FOREIGN KEY (dsr_case_id) REFERENCES dsr_cases(id) ON DELETE CASCADE
);

-- --------------------------------------------------------
-- Table: vehicles
-- Involved vehicles
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS vehicles (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dsr_case_id BIGINT NOT NULL,
    registration_number VARCHAR(50) NOT NULL,
    vehicle_type VARCHAR(50),
    make_model VARCHAR(100),
    FOREIGN KEY (dsr_case_id) REFERENCES dsr_cases(id) ON DELETE CASCADE
);

-- --------------------------------------------------------
-- Table: audit_logs
-- Tracks user actions
-- --------------------------------------------------------
CREATE TABLE IF NOT EXISTS audit_logs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    action VARCHAR(255) NOT NULL,
    entity_name VARCHAR(50),
    entity_id BIGINT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL
);
