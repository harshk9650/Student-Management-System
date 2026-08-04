-- ================================================================
-- Student Management System - Reference Schema
-- NOTE: You do NOT need to run this manually. Spring Boot + Hibernate
-- (spring.jpa.hibernate.ddl-auto=update) creates the database and these
-- tables automatically on first run. This file is provided for reference
-- and for anyone who prefers to provision the schema manually.
-- ================================================================

CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS users (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(100)  NOT NULL,
    email           VARCHAR(150)  NOT NULL UNIQUE,
    password        VARCHAR(255)  NOT NULL,
    role            VARCHAR(20)   NOT NULL,
    enabled         BOOLEAN       NOT NULL DEFAULT TRUE,
    created_at      DATETIME      NOT NULL,
    last_login_at   DATETIME      NULL
);

CREATE TABLE IF NOT EXISTS students (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(100)  NOT NULL,
    age             INT           NOT NULL,
    gender          VARCHAR(20),
    course          VARCHAR(100),
    branch          VARCHAR(100),
    email           VARCHAR(150)  NOT NULL,
    mobile_number   VARCHAR(20),
    address         VARCHAR(255),
    created_at      DATETIME      NOT NULL,
    updated_at      DATETIME      NULL
);

-- A default ADMIN user (admin@sms.com / Admin@123) is created automatically
-- by the application on first startup - see SmsApplication.java.
