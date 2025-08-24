CREATE DATABASE IF NOT EXISTS budget_travel;
USE budget_travel;

CREATE TABLE users (
    id VARCHAR(36) PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE journeys (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    start_location VARCHAR(100) NOT NULL,
    destination VARCHAR(100) NOT NULL,
    extra_places TEXT,
    mood VARCHAR(50),
    start_date DATE NOT NULL,
    duration_days INT NOT NULL,
    budget DECIMAL(10,2) NOT NULL,
    transport_type VARCHAR(50),
    members INT DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE plans (
    id VARCHAR(36) PRIMARY KEY,
    journey_id VARCHAR(36) NOT NULL,
    plan_type VARCHAR(50) NOT NULL,
    total_cost DECIMAL(10,2) NOT NULL,
    transport_cost DECIMAL(10,2) NOT NULL,
    hotel_cost DECIMAL(10,2) NOT NULL,
    food_cost DECIMAL(10,2) NOT NULL,
    plan_details TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (journey_id) REFERENCES journeys(id) ON DELETE CASCADE
);

CREATE TABLE user_interactions (
    id VARCHAR(36) PRIMARY KEY,
    user_id VARCHAR(36) NOT NULL,
    journey_id VARCHAR(36) NOT NULL,
    plan_id VARCHAR(36) NOT NULL,
    interaction_type VARCHAR(50) NOT NULL,
    interaction_data TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (journey_id) REFERENCES journeys(id) ON DELETE CASCADE,
    FOREIGN KEY (plan_id) REFERENCES plans(id) ON DELETE CASCADE
);