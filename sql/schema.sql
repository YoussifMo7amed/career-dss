-- CDSS v2.0 MySQL Schema
CREATE DATABASE IF NOT EXISTS cdss_db;
USE cdss_db;

-- Students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Department Profiles (Pre-filled via Repository but can be synced)
CREATE TABLE IF NOT EXISTS department_profiles (
    id VARCHAR(10) PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    description TEXT,
    ideal_student TEXT,
    core_skills TEXT,
    career_paths TEXT,
    curriculum TEXT
);

-- Assessment Results / History
CREATE TABLE IF NOT EXISTS assessment_history (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    timestamp DATETIME NOT NULL,
    top_department VARCHAR(100),
    confidence_score DOUBLE,
    full_scores_json TEXT, -- Storage of all department scores
    explanation TEXT,
    strengths TEXT,
    improvements TEXT
);
