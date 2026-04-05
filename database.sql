
--------------------------------------------------
-- STUDENTS TABLE
--------------------------------------------------

CREATE TABLE students (
    roll_no VARCHAR2(20) PRIMARY KEY,
    name VARCHAR2(100) NOT NULL,
    email VARCHAR2(100),
    phone VARCHAR2(15),
    semester NUMBER,
    password VARCHAR2(50)
);

--------------------------------------------------
-- COURSES TABLE
--------------------------------------------------

CREATE TABLE courses (
    course_id VARCHAR2(20) PRIMARY KEY,
    name VARCHAR2(100),
    Credits VARCHAR2(20),
    semester NUMBER,
    total_seats NUMBER,
    available_seats NUMBER
);

--------------------------------------------------
-- ENROLLMENTS TABLE
--------------------------------------------------

CREATE TABLE enrollments (
    roll_no VARCHAR2(20),
    course_id VARCHAR2(20),
    PRIMARY KEY (roll_no, course_id),
    FOREIGN KEY (roll_no) REFERENCES students(roll_no) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE
);

--------------------------------------------------
-- SAMPLE STUDENTS
--------------------------------------------------

INSERT INTO students VALUES
('24B11IT078','Student A','a@mail.com','1111111111',1,'3114');

INSERT INTO students VALUES
('24B11IT042','Student B','b@mail.com','2222222222',1,'3114');

INSERT INTO students VALUES
('24B11IT045','Student C','c@mail.com','3333333333',1,'3114');

INSERT INTO students VALUES
('24B11IT030','Student D','d@mail.com','4444444444',1,'3114');

--------------------------------------------------
-- SAMPLE COURSES
--------------------------------------------------

INSERT INTO courses VALUES
('C101','Programming','CS101',1,30,30);

INSERT INTO courses VALUES
('C102','Mathematics','MATH101',1,40,40);

INSERT INTO courses VALUES
('C103','Physics','PHY101',1,35,35);

INSERT INTO courses VALUES
('C201','Data Structures','CS201',2,30,30);

INSERT INTO courses VALUES
('C202','Digital Logic','DL201',2,25,25);

COMMIT;

--------------------------------------------------
-- VERIFY
--------------------------------------------------

SELECT * FROM students;
SELECT * FROM courses;
SELECT * FROM enrollments;

select * from admin;