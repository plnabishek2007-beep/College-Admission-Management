-- ADMIT HUB database setup
-- Run with MySQL 8:
-- mysql -u root -p < admission_db.sql

CREATE DATABASE IF NOT EXISTS admission_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE admission_db;

-- Hibernate JPA creates and updates the schema in MySQL profile.
-- Export a populated schema/data dump after running the application with:
-- mysqldump -u root -p admission_db > admission_db.sql
