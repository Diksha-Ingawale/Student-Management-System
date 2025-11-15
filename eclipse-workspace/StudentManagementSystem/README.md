# 🚀 Student Management System (Java + JDBC + MySQL)

![Java](https://img.shields.io/badge/Java-17-orange?logo=java)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue?logo=mysql)
![JDBC](https://img.shields.io/badge/JDBC-Connector-yellow)

A simple and efficient **Student Management System** built with **Java**, **JDBC**, and **MySQL** using clean **MVC architecture**.
This application allows users to **Add, View, Update, and Delete student records** seamlessly.

---

## 🧩 Features

* ➕ Add New Students
* 📃 View All Students
* ✏️ Update Student Details
* ❌ Delete Student
* 🗄 MySQL Database Integration
* 📦 Clean MVC + DAO Architecture
* ⚡ Fast & Error-Free CRUD Operations

---

## 📁 Project Structure

```
studentapp/
│
├── util/
│   └── DBConnection.java
│
├── model/
│   └── Student.java
│
├── dao/
│   └── StudentDAO.java
│
├── main/
│   └── MainApp.java
│
└── README.md
```

---

## 🛢 Database Setup

Execute the following SQL:

```sql

CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    fee DOUBLE NOT NULL
);

```

---

## 🔧 JDBC Configuration

Update your MySQL credentials in `DBConnection.java`:

```java
private static final String URL = "jdbc:mysql://localhost:3306/studentdb";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

---

## ▶️ How to Run

### **1️ Install Requirements**

* Java 8+
* MySQL
* MySQL Connector/J (JDBC Driver)

### **2️ Import Project**

Open in:
✔ IntelliJ IDEA
✔ Eclipse
✔ VS Code

### **3️ Add JDBC JAR**

`mysql-connector-j-8.x.x.jar`

### **4️ Run Main File**

```
Main.java
```

## 🛠 Technologies Used

* Java
* JDBC
* MySQL
* DAO Pattern
* MVC Architecture

---

## 👩‍💻 Author

**Diksha Ingawale**
💻 Java Developer | Frontend Developer
💡 Passionate about building real-world applications

---


