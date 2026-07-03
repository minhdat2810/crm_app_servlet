CREATE DATABASE crm_app;
USE crm_app;

CREATE TABLE roles(
	id int not null auto_increment,
	name varchar(50) not null,
	description varchar(100),
	
	primary key(id)
)

CREATE TABLE users(
	id int not null auto_increment,
	email varchar(50) not null,
	password varchar(100) not null,
	fullname varchar(100) not null,
	avatar varchar(100),
	role_id int not null,
	
	primary key(id)
)

ALTER TABLE users ADD CONSTRAINT FK_role_id_users FOREIGN KEY(role_id) REFERENCES roles(id);
ALTER TABLE users ADD COLUMN first_name varchar(255);
ALTER TABLE users ADD COLUMN last_name varchar(255);
ALTER TABLE users ADD COLUMN phone varchar(15);

CREATE TABLE status(
	id int not null auto_increment,
	name varchar(50) not null,
	description varchar(100),
	
	primary key(id)
)

CREATE TABLE jobs(
	id int not null auto_increment,
	name varchar(50) not null,
	start_date date,
	end_date date,
	
	primary key(id)
)

CREATE TABLE tasks(
	id int not null auto_increment,
	name varchar(50) not null,
	start_date date,
	end_date date,
	user_id int not null,
	job_id int not null,
	status_id int not null,
	
	primary key(id)
)

ALTER TABLE tasks ADD CONSTRAINT FK_user_id_tasks FOREIGN KEY(user_id) REFERENCES users(id);
ALTER TABLE tasks ADD CONSTRAINT FK_job_id_tasks FOREIGN KEY(job_id) REFERENCES jobs(id);
ALTER TABLE tasks ADD CONSTRAINT FK_status_id_tasks FOREIGN KEY(status_id) REFERENCES status(id);

INSERT INTO roles( name, description ) VALUES ("ROLE_ADMIN", "Quản trị hệ thống");
INSERT INTO roles( name, description ) VALUES ("ROLE_MANAGER", "Quản lý");
INSERT INTO roles( name, description ) VALUES ("ROLE_USER", "Nhân viên");

INSERT INTO status( name ) VALUES ("Chưa thực hiện");
INSERT INTO status( name ) VALUES ("Đang thực hiện");
INSERT INTO status( name ) VALUES ("Đã hoàn thành");

INSERT INTO users(email, password, fullname, avatar, role_id) values
("adim@gmail.com","123456","Nguyen Van Admin", "admin.png",1),
("manager@gmail.com", "123456", "Tran Thi B", "b.png", 2),
("user1@gmail.com", "123456", "Le Van C", "c.png", 3),
("user2@gmail.com", "123456", "Pham Thi D", "d.png", 3);

INSERT INTO jobs(name, start_date, end_date)
VALUES
("Website CRM", "2026-05-01", "2026-06-01"),
("Mobile App", "2026-05-10", "2026-07-01"),
("Landing Page", "2026-05-15", "2026-05-30");

INSERT INTO tasks(name, start_date, end_date, user_id, job_id, status_id)
VALUES
("Thiết kế giao diện", "2026-05-01", "2026-05-05", 3, 1, 2),
("Code Backend", "2026-05-02", "2026-05-20", 1, 1, 2),
("Test API", "2026-05-10", "2026-05-15", 2, 1, 1),
("Làm Login Mobile", "2026-05-11", "2026-05-25", 4, 2, 2),
("Deploy Website", "2026-05-20", "2026-05-28", 1, 3, 1);

-- viết câu query lấy ra thông tin user kèm theo nhóm quyền
SELECT u.id, first_name, last_name,  email, r.name as role_name
FROM users u
JOIN roles r ON u.role_id = r.id

-- ds job bắt đầu từ ngày 05-05-2026
SELECT *
FROM jobs
WHERE start_date >= '2026-05-05'

-- lấy ra task và user thực hiện task
SELECT t.name, u.fullname
FROM tasks t
JOIN users u ON t.user_id = u.id

-- đếm xem mỗi user có bao nhiêu task
SELECT u.fullname, count(t.id) as so_luong_task
FROM users u
JOIN tasks t ON u.id = t.user_id
GROUP BY user_id

-- đếm mỗi status có bao nhiêu task
SELECT s.name, count(t.id) as so_luong_task
FROM status s
JOIN tasks t ON s.id= t.status_id
GROUP BY status_id

-- lấy task có ngày kết thúc gần nhất
SELECT *
FROM tasks
ORDER BY end_date ASC
LIMIT 1

-- lấy ra user có nhiều task nhất
SELECT u.fullname, count(t.id) as so_luong_task
FROM users u
JOIN tasks t ON u.id = t.user_id
GROUP BY user_id
ORDER BY so_luong_task DESC
LIMIT 1

-- show toàn bộ thông tin của 1 task(ai làm, job nào, status gì)
SELECT t.id, t.name, j.name as job_name, u.fullname, t.start_date, t.end_date, s.name as status
FROM tasks t
JOIN users u ON t.user_id = u.id
JOIN jobs j ON t.job_id = j.id
JOIN status s ON t.status_id = s.id

SELECT *
FROM users u
WHERE u.email = ' ' AND u.password = ' ';

-- Mỗi tính năng làm theo các bước sau:
-- Bước 1: Xác định câu truy vấn phục vụ cho tính năng
-- Bước 2: Số lượng tham số phục vụ cho câu truy vấn
-- Bước 3: Xử lý logic


SELECT t.id, t.name, j.name as job_name, t.start_date, t.end_date, t.status_id, s.name as status
					FROM tasks t
					JOIN jobs j ON t.job_id = j.id
					JOIN status s ON t.status_id = s.id
					WHERE t.user_id = 6
					
SELECT fullname, email FROM users WHERE id = 1