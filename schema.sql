-- ============================================================
-- AI Smart Healthcare Assistant — Full Database Schema
-- MySQL 8.0+
-- ============================================================

CREATE DATABASE IF NOT EXISTS healthcare_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE healthcare_db;

-- ─────────────────────────────────────────────
-- TABLE: users
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS users (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name           VARCHAR(150)    NOT NULL,
    email               VARCHAR(255)    NOT NULL UNIQUE,
    age                 INT             NOT NULL,
    gender              ENUM('MALE','FEMALE','OTHER') NOT NULL,
    blood_group         VARCHAR(10),
    known_allergies     TEXT,
    existing_conditions TEXT,
    created_at          DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ─────────────────────────────────────────────
-- TABLE: diagnosis_records
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS diagnosis_records (
    id                  BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id             BIGINT,
    symptoms_entered    TEXT            NOT NULL,
    predicted_diseases  TEXT            NOT NULL,
    precautions         TEXT,
    recommendations     TEXT,
    severity_level      ENUM('LOW','MEDIUM','HIGH','CRITICAL') DEFAULT 'LOW',
    session_id          VARCHAR(100),
    diagnosed_at        DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE SET NULL,
    INDEX idx_user_id    (user_id),
    INDEX idx_session_id (session_id),
    INDEX idx_diagnosed  (diagnosed_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ─────────────────────────────────────────────
-- TABLE: medical_tips
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS medical_tips (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(200)    NOT NULL,
    content     TEXT            NOT NULL,
    category    VARCHAR(50)     NOT NULL,
    icon        VARCHAR(10)     NOT NULL,
    created_at  DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_category (category)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ─────────────────────────────────────────────
-- TABLE: feedback
-- ─────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS feedback (
    id                      BIGINT AUTO_INCREMENT PRIMARY KEY,
    diagnosis_record_id     BIGINT,
    rating                  INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
    comment                 TEXT,
    was_accurate            BOOLEAN,
    submitted_at            DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_feedback_diagnosis FOREIGN KEY (diagnosis_record_id)
        REFERENCES diagnosis_records(id) ON DELETE SET NULL,
    INDEX idx_rating (rating)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- ─────────────────────────────────────────────
-- SAMPLE DATA
-- ─────────────────────────────────────────────
INSERT IGNORE INTO users (full_name, email, age, gender, blood_group, known_allergies, existing_conditions)
VALUES
    ('Arjun Sharma',  'arjun@example.com',  30, 'MALE',   'B+', 'Penicillin',   'None'),
    ('Priya Mehta',   'priya@example.com',  25, 'FEMALE', 'O+', 'None',         'Asthma'),
    ('Ramesh Patel',  'ramesh@example.com', 52, 'MALE',   'A+', 'Sulfa drugs',  'Hypertension, Diabetes'),
    ('Sunita Rao',    'sunita@example.com', 38, 'FEMALE', 'AB+','Aspirin',      'Migraine'),
    ('Vikram Singh',  'vikram@example.com', 45, 'MALE',   'O-', 'None',         'None');
