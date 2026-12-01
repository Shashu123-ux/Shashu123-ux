CREATE DATABASE IF NOT EXISTS campus_event_db;
USE campus_event_db;

CREATE TABLE IF NOT EXISTS users (
  user_id INT PRIMARY KEY AUTO_INCREMENT,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL UNIQUE,
  phone VARCHAR(20) NOT NULL,
  department VARCHAR(100) NOT NULL,
  semester VARCHAR(30) NOT NULL,
  password CHAR(64) NOT NULL,
  security_question VARCHAR(255) NOT NULL,
  security_answer CHAR(64) NOT NULL,
  role ENUM('Admin','Student') NOT NULL DEFAULT 'Student',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS events (
  event_id INT PRIMARY KEY AUTO_INCREMENT,
  event_name VARCHAR(150) NOT NULL,
  description TEXT,
  category VARCHAR(60) NOT NULL,
  venue VARCHAR(120) NOT NULL,
  event_date DATE NOT NULL,
  event_time TIME NOT NULL,
  organizer VARCHAR(120) NOT NULL,
  capacity INT NOT NULL,
  status ENUM('Active','Closed','Cancelled') NOT NULL DEFAULT 'Active'
);

CREATE TABLE IF NOT EXISTS registrations (
  registration_id INT PRIMARY KEY AUTO_INCREMENT,
  user_id INT NOT NULL,
  event_id INT NOT NULL,
  registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  attendance_status ENUM('Registered','Attended','Absent') NOT NULL DEFAULT 'Registered',
  CONSTRAINT uq_student_event UNIQUE (user_id,event_id),
  CONSTRAINT fk_registration_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
  CONSTRAINT fk_registration_event FOREIGN KEY (event_id) REFERENCES events(event_id) ON DELETE CASCADE
);

-- SHA-256 hashes: Admin@123 and Student@123
INSERT INTO users (full_name,email,phone,department,semester,password,security_question,security_answer,role)
VALUES ('System Administrator','admin@campus.edu','9999999999','Administration','N/A','e86f78a8a3caf0b60d8e74e5942aa6d86dc150cd3c03338aef25b7d2d7e3acc7','What is your favorite color?','16477688c0e00699c6cfa4497a3612d7e83c532062b64b250fed8908128ed548','Admin')
ON DUPLICATE KEY UPDATE email=email;
INSERT INTO users (full_name,email,phone,department,semester,password,security_question,security_answer,role)
VALUES ('Demo Student','student@campus.edu','9888888888','Computer Science','6','b2a1f4fd0a460606b34c8913e2981dac8d2e283d778aba586c416ee2629bfa54','What is your hometown?','16477688c0e00699c6cfa4497a3612d7e83c532062b64b250fed8908128ed548','Student')
ON DUPLICATE KEY UPDATE email=email;
INSERT INTO events(event_name,description,category,venue,event_date,event_time,organizer,capacity,status) VALUES
('Annual Cultural Fest','Music, dance, and student performances','Cultural','Main Auditorium','2026-09-10','10:00:00','Student Council',250,'Active'),
('Java Workshop','Hands-on introduction to modern Java','Workshop','Lab 3','2026-09-18','14:00:00','Computer Science Department',50,'Active'),
('Inter-Department Football','Campus football tournament','Sports','College Ground','2026-10-02','08:30:00','Sports Committee',120,'Active');
