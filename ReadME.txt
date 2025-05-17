# LibManagementSystem Project in OOP and MySQL
Library-Management System (Project in OOP with Java and Database System MySQl

# 📚 Library Management System

## 👨‍💻 Developed by: 2SW Coders

### 👥 Group Members:
1. **Muhammad Waleed Qureshi**
2. **Sharjeel Ahmed Memon**
3. **Saifullah**

---

## 📝 Project Description

The **Library Management System** is a desktop-based Java application developed using **Object-Oriented Programming (OOP)** principles and integrated with **MySQL** for database management. This system is designed to handle basic library operations such as:

- Issuing books to students
- Returning issued books
- Viewing available and issued books
- Managing student and book records

It provides a simple and user-friendly **Graphical User Interface (GUI)** built with **Java Swing**.

---

## 💻 Technologies Used

| Technology        | Purpose                             |
|-------------------|-------------------------------------|
| Java (OOP)        | Core application development        |
| Java Swing        | GUI for user interaction            |
| MySQL             | Backend database management         |
| JDBC              | Java-MySQL database connectivity    |

---

## 🧩 Key Features

- 📋 View Available & Issued Books
- ➕ Add and Manage Book Information
- 👨‍🎓 Add and Manage Student Information
- 📖 Issue Books to Students
- 🔁 Return Books and Update Status
- 🔒 Error Handling and Input Validation

---


💾 Database Structure:
Database Name: library_management_system

Tables:
1. booksInfo
   book_id (INT, Primary Key),
   title (VARCHAR),
   author (VARCHAR),
   Availability_Status ENUM('Available', 'Issued') DEFAULT 'Available'

2. studentsInfo
   std_id (INT, Primary Key),
   std_name (VARCHAR),
   department (VARCHAR),
   Semester (int),
   year (int),
   PhoneNo (int)

3. Transaction_Info
   std_ID (INT, foriegn Key),
    Book_ID (INT, foriegn key),
    Issue_Date DATE,
    Return_Date DATE

## 🛠️ Setup Instructions

1. **Clone the Repository** (if hosted on GitHub or similar):
   ```bash
   git clone https://github.com/your-repo/library-management-system.git
   cd library-management-system


