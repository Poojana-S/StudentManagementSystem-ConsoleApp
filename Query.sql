CREATE DATABASE SMS;

USE DATABASE SMS;

CREATE TABLE Students(
    id INT PRIMARY KEY,
    name VARCHAR(50),
    email VARCHAR(100),
    department VARCHAR(10),
    marks DECIMAL(10,2);
);


INSERT INTO Students VALUES (101, 'Poojana S', 'poojanas222@gmail.com', 'CSE', 90.0);
INSERT INTO Students (id, name, email, department, marks) VALUES (102, 'Poova', 'poonguzhali799@gmail.com', 'CSE', 95.0);
INSERT INTO Students (id, name, email, department, marks) VALUES (103, 'Mitra', 'mitra@gmail.com', 'AIDS', 85.0);
INSERT INTO Students (id, name, email, department, marks) VALUES (104, 'Rahul', 'rahul@gmail.com', 'CSE', 88);
INSERT INTO Students VALUES (105,'Kavin','kavin@gmail.com','IT',82);

SELECT * FROM Students WHERE id=103;

SELECT * FROM Students WHERE department='CSE';

UPDATE Students SET marks = 90 WHERE id = 105;

DELETE FROM Students WHERE id=102;

