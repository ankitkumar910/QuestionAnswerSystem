# Question-Answer System

A Java-based CLI application for managing questions and answers using Hibernate ORM and MySQL.

---

## 📋 Table of Contents

- [Architecture](#architecture)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Setup](#setup)
- [Usage](#usage)
- [Troubleshooting](#troubleshooting)

---

## 🏗️ Architecture

### System Architecture Diagram

```mermaid
graph TB
    UI["CLI User Interface<br/>(Scanner Input)"]
    APP["App.java<br/>(Main Entry Point)"]
    QSVC["QuestionService<br/>(Business Logic)"]
    ASVC["AnswerService<br/>(Business Logic)"]
    QDAO["QuestionDao<br/>(Data Access)"]
    ADAO["AnswerDao<br/>(Data Access)"]
    UTIL["HibernateUtil<br/>(Session Factory)"]
    HBN["Hibernate ORM<br/>(ORM Framework)"]
    MYSQL["MySQL Database<br/>(Persistent Storage)"]
    
    UI -->|Input Commands| APP
    APP -->|Add/Show/Update/Delete| QSVC
    APP -->|Add/Show/Update/Delete| ASVC
    QSVC -->|Database Operations| QDAO
    ASVC -->|Database Operations| ADAO
    QDAO -->|Manages Sessions| UTIL
    ADAO -->|Manages Sessions| UTIL
    UTIL -->|Provides Sessions| HBN
    HBN -->|SQL Queries| MYSQL
```

### Entity Relationship Diagram

```mermaid
erDiagram
    QUESTION ||--|| ANSWER : "has one"
    QUESTION {
        int id PK "Auto-generated Primary Key"
        string questionText "Question content"
        int answer_id FK "Foreign Key to Answer"
    }
    ANSWER {
        int id PK "Auto-generated Primary Key"
        string answerText "Answer content"
    }
```

---

## 🛠️ Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Java 11+ |
| Build Tool | Maven 3.6+ |
| ORM | Hibernate Core 7.4.0 |
| Database | MySQL 5.7+ / 8.0+ |
| JDBC Driver | MySQL Connector/J 9.6.0 |
| Testing | JUnit 3.8.1 |

---

## ✅ Prerequisites

- Java 11+ installed
- Maven 3.6+ installed
- MySQL server running
- MySQL root access or user with CREATE DATABASE privilege

---

## 🚀 Setup

### 1. Create Database

```bash
mysql -u root -p
```

```sql
CREATE DATABASE IF NOT EXISTS questiondb;
USE questiondb;
```

### 2. Update Credentials

Edit `src/main/resources/hibernate.cfg.xml`:

```xml
<property name="connection.username">root</property>
<property name="connection.password">your_password</property>
<property name="connection.url">jdbc:mysql://localhost:3306/questiondb</property>
```

### 3. Build & Run

```bash
# Build project
mvn clean install

# Run application
mvn exec:java -Dexec.mainClass="org.projects.App"
```

Hibernate automatically creates the required tables.

---

## 📚 Usage

Run the application to see the menu:

```
Choose one option
1. Add question
2. Show all question
3. Show all the answers
4. Update Question
5. Update Answer
6. Remove question
7. Remove Answer
8. Show Question-Answer

Your Choice - 
```

---

## 📁 Project Structure

```
src/main/java/org/projects/
├── App.java                 # Main entry point
├── entity/                  # JPA entities
│   ├── Question.java
│   └── Answer.java
├── dao/                     # Data access layer
│   ├── QuestionDao.java
│   └── AnswerDao.java
├── service/                 # Business logic
│   ├── QuestionService.java
│   └── AnswerService.java
├── pojo/
│   └── QuestionAnswer.java  # DTO for Q&A pairs
└── Util/
    └── hibernateUtil.java   # Hibernate session factory
```

---

## 🔧 Troubleshooting

| Error | Solution |
|-------|----------|
| Connection refused | Start MySQL: `net start MySQL80` (Windows) or `brew services start mysql` (Mac) |
| No suitable driver | Run `mvn clean install` to download MySQL JDBC driver |
| Database not found | Create database: `CREATE DATABASE questiondb;` |
| Dependency not found | Update cache: `mvn clean install -U` |

---

## 📝 Database Schema

Hibernate auto-creates these tables:

```sql
CREATE TABLE answer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    answer_text VARCHAR(255)
);

CREATE TABLE question (
    id INT AUTO_INCREMENT PRIMARY KEY,
    question_text VARCHAR(255),
    answer_id INT UNIQUE,
    FOREIGN KEY (answer_id) REFERENCES answer(id)
);
