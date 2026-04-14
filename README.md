# 🚀 Spring Boot Batch Processing (CSV → H2 Database)

---

## 📌 Overview

This project demonstrates **Spring Batch processing** using:

* 📂 CSV file upload via API
* ⚙️ Data validation & transformation
* 🔄 Chunk-based processing (handles millions of records)
* 🗄️ H2 in-memory database storage

---

## 🧠 Features

* Upload CSV file via REST API
* Store file inside project (`uploads/`)
* Validate file (type, size, header)
* Process data before DB insert:

    * Trim spaces
    * Convert name to uppercase
    * Validate email
    * Skip invalid records
    * Extract email domain
* Batch processing using chunk (1000 records)
* H2 database auto-creation

---

## 📁 Project Structure

```
spring-batch-csv/
 ├── uploads/                  
 ├── generate_users.sh         
 ├── src/main/java/com/example/
 │   ├── controller/
 │   ├── config/
 │   ├── entity/
 │   ├── processor/
 │   └── BatchApplication.java
 │
 ├── src/main/resources/
 │   ├── application.properties
 │   └── schema.sql (optional)
 │
 └── README.md
```

---

## ⚙️ Configuration

### 📌 application.properties

```properties
server.port=8080

file.upload.dir=uploads/

spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

spring.jpa.hibernate.ddl-auto=create
spring.jpa.show-sql=true

spring.batch.job.enabled=false
spring.batch.initialize-schema=always
```

---

## 🗄️ H2 Database Setup

### 🔑 Login to H2 Console

Open browser:

http://localhost:8082/h2-console

Enter:

* JDBC URL: jdbc:h2:mem:testdb
* Username: sa
* Password: (leave empty)

Click **Connect**

---

### 🔍 Verify Data

```sql
SELECT * FROM EMPLOYEE;
```

---

## 📤 Upload CSV API

### Endpoint

POST http://localhost:8080/batch/upload

### Request

* Method: POST
* Body → form-data
* Key: `file`
* Value: upload CSV file

---

## 📂 File Storage

All uploaded files are stored in:

uploads/

---

## 🔄 Processing Flow

Upload File → Save → Validate
→ Trigger Batch Job
→ Reader → Processor → Writer
→ Insert into H2 DB

---

## 🧾 Sample CSV Format

```
id,name,email
1,John Doe,john@test.com
2,Jane Doe,jane@test.com
3,InvalidUser,invalidemail
```

---

## ⚙️ Data Processing Logic

* Trim spaces
* Convert name to UPPERCASE
* Validate email
* Skip invalid rows
* Extract domain

---

## 📜 Generate Large CSV File

```bash
chmod +x generate_users.sh
./generate_users.sh
```

Output:
uploads/users.csv

---

## ⚡ Performance

* Chunk size: 1000
* Supports millions of records
* Memory efficient
* For run job at startup configure below properties 
```bash
spring.batch.job.enabled=true
spring.batch.job.name=importUserJob
```
* Also I have added CommandLineRunner to run job at application start
* Run spring batch job using controller
```bash
POST http://localhost:8082/job/run
```
* Run spring batch job using controller
```bash
POST http://localhost:8082/job/run
```
* Added Scheduler also
---

## ❗ Important Notes

* Use table name `EMPLOYEE` (not `USER`)
* File path is configurable
* Batch runs via API trigger

---

## 🧠 Key Concepts

* Spring Batch architecture
* Chunk processing
* JobParameters
* @StepScope
* Data validation

---

## 🚀 Future Enhancements

* Parallel processing
* Job status API
* Failed records export
* File archiving

---

## 👩‍💻 Author

**Pratiksha Nagoshe**

---

## 💡 Purpose

This project is designed for:

* Learning Spring Batch
* Interview preparation
* Real-world batch processing

---
