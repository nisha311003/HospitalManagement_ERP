# 🏥 Hospital Management ERP (Hibernate JPA)

This project is a **Hospital Management ERP System** developed using **Java, Hibernate, and JPA**.  
The main objective of this project is to understand different types of **JPA entity relationships** and perform CRUD operations using Hibernate ORM.

The system manages hospital data such as Patients, Doctors, Departments, Appointments, Prescriptions, and Medical Records.

---

## 📌 Project Structure

```
HospitalManagementERP
│── src/main/java/com/lpu
│ ├── entity
│ │ ├── Appointment.java
│ │ ├── Department.java
│ │ ├── Doctor.java
│ │ ├── MedicalRecord.java
│ │ ├── Patient.java
│ │ └── Prescription.java
│ │
│ ├── service
│ │ ├── AppointmentService.java
│ │ ├── DepartmentService.java
│ │ ├── DoctorPatientService.java
│ │ ├── DoctorService.java
│ │ └── PatientService.java
│ │
│ └── App.java
│
│── src/main/resources/META-INF
│ └── persistence.xml
│
│── pom.xml
```
---
## ⚙️ Technologies Used

- Java
- Hibernate ORM
- Jakarta Persistence (JPA)
- Maven
- MySQL 
- IntelliJ IDEA
  
---

## 🧩 Entities

- Patient
- Doctor
- Department
- Appointment
- Prescription
- MedicalRecord

---

## 🔗 JPA Relationships Implemented

1. **One-to-One (Unidirectional)**  
   Patient → MedicalRecord  

2. **One-to-One (Unidirectional)**  
   Appointment → Prescription  

3. **One-to-Many (Bidirectional)**  
   Department ↔ Doctor  

4. **One-to-Many (Unidirectional)**  
   Doctor → Appointment  

5. **Many-to-Many (Bidirectional)**  
   Doctor ↔ Patient  

---

## 🏗️ Architecture

The project follows a layered architecture:

- **Entity Layer** → Database mapping using JPA annotations  
- **Service Layer** → Business logic and CRUD operations  
- **Main Class (App.java)** → Application execution  

---

## 🚀 How to Run

### 1️⃣ Clone Repository

```bash
git clone https://github.com/nisha311003/HospitalManagementERP.git
```

### Configure Database

```bash
src/main/resources/META-INF/persistence.xml
```
Update database URL, username, and password.

---

### 🗄️ Database Tables

The following tables will be created:

- patients

- doctors

- departments

- appointments

- prescriptions

- medical_records

- patient_doctors (join table)
  
---

### 📚 Learning Outcomes

- Understanding JPA relationship mappings

- Difference between unidirectional and bidirectional relationships

- Cascade types and entity ownership

- Hibernate persistence context

- Real-world ORM design concepts

---

### 👩‍💻 Author

Nisha Agrawal
Computer Science Engineering Student

---

### ⭐ Future Improvements

- Spring Boot Integration

- REST APIs

- Frontend UI

- Authentication System

---


