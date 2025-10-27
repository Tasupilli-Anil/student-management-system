# 🎓 Student Management System (Spring Boot + Rest API + PostgreSQL)
📖 Overview

The Student Management System is a Spring Boot–based RESTful web application designed to manage student information efficiently.
It enables users to create, retrieve, update, and delete student details, as well as assign address information to specific students.
This project is ideal for beginners learning Spring Boot, JPA/Hibernate, and REST API development, showcasing clean architecture and practical database integration with PostgreSQL.

---

## 🚀 Features  

- ✅ Add new student records  
- ✅ Assign address details to a student using their ID  
- ✅ Fetch all student records in JSON format  
- ✅ Update or delete individual or all student records  
- ✅ Well-structured layers (Controller, Service, Repository, Model)  
- ✅ Uses PostgreSQL with JPA/Hibernate for persistence  

---

## 🧠 Tech Stack  

**Language:** Java 17+  
**Framework:** Spring Boot 3.x  
**ORM:** Spring Data JPA / Hibernate  
**Database:** PostgreSQL  
**Build Tool:** Maven  
**IDE:** IntelliJ IDEA / Spring Tool Suite (STS)  
**Testing Tool:** Postman / REST Client  

---

## 🔗 API Endpoints  

**POST** → `/api/students` → Add a new student  
**GET** → `/api/students` → Retrieve all students  
**GET** → `/api/students/{id}` → Retrieve student by ID  
**POST** → `/api/students/{id}/address` → Add address to a specific student  
**PUT** → `/api/students/{id}` → Update a student by ID  
**DELETE** → `/api/students/{id}` → Delete a student by ID  
**DELETE** → `/api/students` → Delete all student records  

## 🗂️ Project Structure
student-management-system/
│
├── src/
│ ├── main/
│ │ ├── java/
│ │ │ └── com/anil/studentmanagementsystem/
│ │ │ ├── controllers/
│ │ │ │ ├── AddressController.java
│ │ │ │ └── StudentController.java
│ │ │ │
│ │ │ ├── dto/
│ │ │ │ └── AddressRequest.java
│ │ │ │
│ │ │ ├── model/
│ │ │ │ ├── Address.java
│ │ │ │ └── Student.java
│ │ │ │
│ │ │ ├── repository/
│ │ │ │ ├── AddressRepository.java
│ │ │ │ └── StudentRepository.java
│ │ │ │
│ │ │ ├── service/
│ │ │ │ ├── AddressService.java
│ │ │ │ ├── StudentService.java
│ │ │ │ └── impl/
│ │ │ │ ├── AddressServiceImpl.java
│ │ │ │ └── StudentServiceImpl.java
│ │ │ │
│ │ │ └── StudentManagementSystemApplication.java
│ │ │
│ │ └── resources/
│ │ ├── application.properties
│ │ └── static/
│ │
│ └── test/
│
├── .gitignore
├── pom.xml
├── HELP.md
├── mvnw
├── mvnw.cmd
└── test.http


---

## 🧪 Sample API Usage (via `test.http`)  

### ➕ Add a New Student  
POST http://localhost:8080/api/students

Content-Type: application/json

{
"firstName": "Anil",
"lastName": "Tasupilli",
"email": "anil@example.com
",
"enrollmentNumber": "21A91A05C4"
}



### 🏠 Add Address to Student (ID = 1)  
POST http://localhost:8080/api/students/1/address

Content-Type: application/json

{
"street": "Main Road",
"city": "Anaparthy",
"state": "Andhra Pradesh",
"zipCode": "533342"
}


### 📄 Get All Students  
GET http://localhost:8080/api/students


---

## ⚙️ How to Run the Project  

1. **Clone the repository**  
   ```bash
   git clone https://github.com/<your-username>/student-management-system.git

2. **Navigate to the project directory**
     cd student-management-system

3. **Configure PostgreSQL in application.properties**
      spring.datasource.url=jdbc:postgresql://localhost:5432/studentdb
      spring.datasource.username=postgres
      spring.datasource.password=your_password
      spring.jpa.hibernate.ddl-auto=update

4. **Run the project**
      mvn spring-boot:run



