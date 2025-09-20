show databases;

use studentmanagementsystem;

CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,   -- Auto-incrementing ID as the primary key
    firstname VARCHAR(100),              -- First name of the student
    middleName VARCHAR(100),             -- Middle name of the student
    surname VARCHAR(100),                -- Surname of the student
    prn INT,                             -- PRN (should be INT if it's a number)
    Address VARCHAR(255),                -- Address of the student
    phn BIGINT,                          -- Phone number (BIGINT to store long values)
    email VARCHAR(100),                  -- Email ID of the student
    class10 FLOAT,                       -- Class 10 percentage (Float to allow decimals)
    class12 FLOAT,                       -- Class 12 percentage (Float to allow decimals)
    Adhaar BIGINT,                       -- Aadhar number (BIGINT)
    mothername VARCHAR(100),             -- Mother's name
    sDate DATE,                          -- Date of birth
    course VARCHAR(50),                  -- Course (like B.Tech, BCA, etc.)
    branch VARCHAR(50)                   -- Branch (like Computer Science, IT, etc.)
);


drop table stud1;
INSERT INTO stud1 (name, mother_name, prn, dob, address, phone, email_id, class_10, class_12, aadhar_no, course, branch) 
VALUES ('John Doe', 'Michael Doe', '2021101234', '2002-05-15', '123 Maple Street, NY', '9876543210', 
        'johndoe@example.com', 85.50, 88.25, '123456789012', 'B.Tech', 'Computer Science');

select * from students;
ALTER TABLE stud1 ADD COLUMN mothername VARCHAR(100);

ALTER TABLE stud1 DROP COLUMN mothername;
drop database studentmanagementsystem;


