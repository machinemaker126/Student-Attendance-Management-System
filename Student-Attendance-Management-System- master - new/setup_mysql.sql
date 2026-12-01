CREATE DATABASE IF NOT EXISTS sams_db;
USE sams_db;

DROP TABLE IF EXISTS attendance;
DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS course;
DROP TABLE IF EXISTS section;
DROP TABLE IF EXISTS years;
DROP TABLE IF EXISTS coursecode;
DROP TABLE IF EXISTS semister;
DROP TABLE IF EXISTS admin;

CREATE TABLE admin (
    name VARCHAR(20) PRIMARY KEY,
    contact BIGINT NOT NULL UNIQUE,
    username VARCHAR(20) NOT NULL UNIQUE,
    password VARCHAR(20)
);

CREATE TABLE semister (
    sem VARCHAR(20) PRIMARY KEY
);

CREATE TABLE coursecode (
    course_code VARCHAR(20) PRIMARY KEY
);

CREATE TABLE years (
    year INT PRIMARY KEY
);

CREATE TABLE section (
    sec VARCHAR(10) PRIMARY KEY
);

CREATE TABLE course (
    course_id VARCHAR(20),
    course_name VARCHAR(20),
    sem VARCHAR(20),
    lecture_name VARCHAR(20),
    year INT,
    UNIQUE (course_id, year),
    FOREIGN KEY (course_id) REFERENCES coursecode(course_code),
    FOREIGN KEY (sem) REFERENCES semister(sem) ON DELETE CASCADE,
    FOREIGN KEY (lecture_name) REFERENCES admin(name) ON DELETE CASCADE,
    FOREIGN KEY (year) REFERENCES years(year) ON DELETE CASCADE
);

CREATE TABLE student (
    USN VARCHAR(20) PRIMARY KEY,
    name VARCHAR(25),
    course_id VARCHAR(20),
    sem VARCHAR(20),
    sec VARCHAR(10),
    FOREIGN KEY (course_id) REFERENCES coursecode(course_code) ON DELETE CASCADE,
    FOREIGN KEY (sem) REFERENCES semister(sem) ON DELETE CASCADE,
    FOREIGN KEY (sec) REFERENCES section(sec) ON DELETE CASCADE
);

CREATE TABLE attendance (
    USN VARCHAR(20),
    course_id VARCHAR(20),
    no_of_attended_classes INT DEFAULT 0,
    no_of_classes_absent INT DEFAULT 0,
    total_classes INT DEFAULT 0,
    year INT,
    attendance_percent DECIMAL(5,2) DEFAULT 0.00,
    sem VARCHAR(20),
    FOREIGN KEY (USN) REFERENCES student(USN) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES coursecode(course_code) ON DELETE CASCADE,
    FOREIGN KEY (year) REFERENCES years(year) ON DELETE CASCADE,
    FOREIGN KEY (sem) REFERENCES semister(sem) ON DELETE CASCADE
);

-- Seed initial data
INSERT INTO admin VALUES ('admin_name', 9898989898, 'admin', 'adminpass');
INSERT INTO admin VALUES ('AKSHAY R', 9000000001, 'AKSHAY R', '123456789');
INSERT INTO admin VALUES ('ABINAV A', 9000000002, 'ABINAV A', '123456789');
INSERT INTO admin VALUES ('AJITH SAJI', 9000000003, 'AJITH SAJI', '123456789');
INSERT INTO admin VALUES ('ADITHYAN PRADEEP', 9000000004, 'ADITHYAN PRADEEP', '123456789');

INSERT INTO semister VALUES ('3rd Semister');
INSERT INTO semister VALUES ('4th Semister');
INSERT INTO semister VALUES ('5th Semister');
INSERT INTO semister VALUES ('6th Semister');
INSERT INTO semister VALUES ('7th Semister');
INSERT INTO semister VALUES ('8th Semister');

INSERT INTO coursecode VALUES ('17CS31');

INSERT INTO years VALUES (2018);
INSERT INTO years VALUES (2019);

INSERT INTO section VALUES ('A Section');
INSERT INTO section VALUES ('B Section');

-- Stored Procedures
DROP PROCEDURE IF EXISTS cpr;
DELIMITER //
CREATE PROCEDURE cpr()
BEGIN
    UPDATE attendance SET total_classes = total_classes + 1;
END //
DELIMITER ;

DROP PROCEDURE IF EXISTS cpr2;
DELIMITER //
CREATE PROCEDURE cpr2()
BEGIN
    UPDATE attendance SET attendance_percent = IF(total_classes > 0, (100.0 * no_of_attended_classes) / total_classes, 0.00);
END //
DELIMITER ;

-- Triggers for USN length validation
DROP TRIGGER IF EXISTS usntr_ins;
DELIMITER //
CREATE TRIGGER usntr_ins BEFORE INSERT ON student
FOR EACH ROW
BEGIN
    IF CHAR_LENGTH(NEW.USN) != 10 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Enter Correct USN (must be 10 characters)';
    END IF;
END //
DELIMITER ;

DROP TRIGGER IF EXISTS usntr_upd;
DELIMITER //
CREATE TRIGGER usntr_upd BEFORE UPDATE ON student
FOR EACH ROW
BEGIN
    IF CHAR_LENGTH(NEW.USN) != 10 THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Enter Correct USN (must be 10 characters)';
    END IF;
END //
DELIMITER ;

-- View v1
CREATE OR REPLACE VIEW v1 AS
SELECT A.USN, A.course_id, C.course_name, A.no_of_attended_classes, A.no_of_classes_absent, A.total_classes, A.attendance_percent, A.year, A.sem
FROM attendance A
JOIN course C ON A.course_id = C.course_id;
