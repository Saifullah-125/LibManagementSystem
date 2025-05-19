CREATE DATABASE IF NOT EXISTS library_management_system;

use library_management_system;
 
CREATE TABLE IF NOT EXISTS login (
         username VARCHAR(50) NOT NULL PRIMARY KEY,
       password VARCHAR(50) NOT NULL
       );
       
INSERT INTO login (username, password) VALUES ('admin', 'admin');
 CREATE TABLE IF NOT EXISTS BooksInfo (
         Book_ID INT PRIMARY KEY,
         Book_Title VARCHAR(200),
         Author VARCHAR(100)
    );
    
 CREATE TABLE IF NOT EXISTS StudentsInfo (
         Std_ID INT PRIMARY KEY,
         Std_name VARCHAR(100),
         Department VARCHAR(100),
         Semester INT,
         Year INT,
         Phone_Number BIGINT
    );
    
    insert into StudentsInfo(Std_id, Std_Name, Department, Semester, year, Phone_Number) value (9, 'Danish', 'LLb', 4, 2024, 034243434);
    update studentsinfo set Std_name = 'Akber' where Std_id = 3;
         
     ALTER TABLE BooksInfo
ADD COLUMN Availability_Status ENUM('Available', 'Issued') DEFAULT 'Available';
drop table Transaction_Info;
CREATE TABLE Transaction_Info (
    
    Std_ID INT,
    Book_ID INT,
    Issue_Date DATE,
    Return_Date DATE,
    FOREIGN KEY (Std_ID) REFERENCES StudentsInfo(Std_ID),
    FOREIGN KEY (Book_ID) REFERENCES BooksInfo(Book_ID),
    primary key (Std_id, Book_ID)
);


	