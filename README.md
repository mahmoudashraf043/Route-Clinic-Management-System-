# 🏥 Clinic Management System (Backend REST API)

A secure, role-based RESTful backend API built with **Java 17+**, **Spring Boot 3**, and **Oracle Database** to manage daily clinic operations. The system streamlines appointment scheduling, doctor availability, patient visits, medical records, and billing workflows with strict business rule enforcement.

---

## 🛠️ Tech Stack

* **Language:** Java 17+
* **Framework:** Spring Boot 3
* **Security:** Spring Security + JWT (JSON Web Tokens)
* **Data Persistence:** Spring Data JPA / Hibernate
* **Database:** Oracle Database
* **API Testing:** Postman (JSON)

---

## 👥 User Roles & Permissions

The system enforces strict role-based access control (RBAC) across three distinct user roles:

| Role | Description | Key Capabilities |
| :--- | :--- | :--- |
| **ADMIN** | Clinic Administrator *(Seeded account only; no public registration)* | • Manage medical specialties<br>• Register doctors & assign specialties/fees<br>• View/cancel any appointment<br>• View invoices & record patient payments |
| **DOCTOR** | Medical Practitioner *(Created by Admin)* | • Manage weekly working schedules & slot durations<br>• View personal appointments<br>• Update appointment status (`CONFIRMED`, `COMPLETED`, `NO_SHOW`)<br>• Create medical records (diagnosis, notes, prescriptions) |
| **PATIENT** | Clinic Customer *(Self-registration)* | • Browse specialties, doctors, and available time slots<br>• Book and cancel personal appointments (up to 24h prior)<br>• View personal medical records, invoices, and payment history |

---

## 🔄 System Workflow

1. **Clinic Setup:** The `ADMIN` creates medical specialties (e.g., Cardiology, Pediatrics) and registers doctors.
2. **Schedule Configuration:** Each `DOCTOR` defines their weekly working hours and visit duration (e.g., Monday `09:00–13:00`, `30-minute` slots).
3. **Patient Onboarding:** A `PATIENT` self-registers and authenticates via JWT.
4. **Slot Discovery & Booking:** The patient browses doctors by specialty, checks free slots for a target date, and books an available slot.
5. **Visit Execution:** The appointment progresses through valid lifecycle states (`BOOKED` $\rightarrow$ `CONFIRMED` $\rightarrow$ `COMPLETED`, or `CANCELLED` / `NO_SHOW`).
6. **Post-Visit Documentation:** Once marked `COMPLETED`, the doctor records the diagnosis, clinical notes, and prescription.
7. **Automated Billing:** Completing a visit automatically generates an `UNPAID` invoice matching the doctor's consultation fee. The admin records payments until the invoice reaches `PAID` status.

---

## 📊 Appointment & Invoice Lifecycles

### Appointment Statuses
* `BOOKED` — Slot reserved by the patient.
* `CONFIRMED` — Patient has arrived and is ready for the visit.
* `COMPLETED` — Visit finished; triggers medical record eligibility and invoice generation.
* `CANCELLED` — Appointment cancelled; the time slot becomes available again.
* `NO_SHOW` — Patient failed to attend the scheduled visit.

### Invoice Statuses
* `UNPAID` — Initial state upon visit completion (`paidAmount = 0`).
* `PARTIALLY_PAID` — Partial payment recorded (`0 < paidAmount < totalAmount`).
* `PAID` — Full consultation fee settled (`paidAmount == totalAmount`).

---

## 🗄️ Domain Model Overview

* **User** *(Base Entity)*: `id`, `name`, `email`, `password`, `role`
* **Patient** *(Extends User)*: `dateOfBirth`, `gender`, `phone`, `address`
* **Doctor** *(Extends User)*: `licenseNumber`, `consultationFee`, `bio`, `specialty`
* **Specialty**: `id`, `name`, `description`
* **DoctorSchedule**: `id`, `dayOfWeek`, `startTime`, `endTime`, `slotDurationMinutes`
* **Appointment**: `id`, `appointmentDate`, `startTime`, `endTime`, `status`
* **MedicalRecord**: `id`, `diagnosis`, `notes`, `prescription`, `createdAt`
* **Invoice**: `id`, `totalAmount`, `paidAmount`, `status`
* **Payment**: `id`, `amount`, `paymentDate`, `paymentMethod`

---

## 🛡️ Core Business Rules

* **Authentication & Privacy:** Unique emails enforced; passwords hashed before storage. Patients can only access their own records, and doctors can only manage their own appointments.
* **Booking Integrity:** Appointments must align strictly with the doctor's configured working hours and slot boundaries. Concurrent/overlapping active bookings for the same doctor are prevented.
* **Cancellation Policy:** Patients may only cancel appointments at least **24 hours** prior to the scheduled start time.
* **1-to-1 Post-Visit Artifacts:** Every `COMPLETED` appointment generates exactly **one** `Invoice` (equal to the doctor's consultation fee) and allows **one** `MedicalRecord`.
* **Payment Validation:** Recorded payment amounts cannot exceed the remaining unpaid balance on an invoice.

---

## 🚀 Getting Started

### Prerequisites
* Java Development Kit (JDK) 17 or higher
* Maven 3.8+
* Oracle Database instance (local or Docker)
* Postman (for API testing)

### Configuration
Update `src/main/resources/application.properties` (or `application.yml`) with your Oracle Database credentials and JWT secret:

```properties
# Oracle Database Configuration
spring.datasource.url=jdbc:oracle:thin:@//localhost:1521/XEPDB1
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password
spring.datasource.driver-class-name=oracle.jdbc.OracleDriver

# JPA / Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT Configuration
app.jwt.secret=your_base64_encoded_secret_key
app.jwt.expiration-ms=86400000
```

### Running the Application
```bash
# Clone the repository
git clone https://github.com/your-username/clinic-management-system.git
cd clinic-management-system

# Build and run the project
./mvnw spring-boot:run
```

---

## 🧪 Testing with Postman

1. **Authenticate as Seed Admin:** Send a `POST` request to `/api/auth/login` using the seeded admin credentials to retrieve a Bearer JWT.
2. **Setup Clinic Data:** Use the Admin token to create specialties and register doctors.
3. **Configure Schedule:** Log in as a Doctor and define weekly availability slots.
4. **Book & Complete Visit:** Register a Patient, query free slots, book an appointment, and transition the visit through to `COMPLETED` to test medical records and invoice payments.

---

## 📁 Project Structure

```text
src/main/java/com/clinic/
├── config/          # Security, JWT filters, and data seeding
├── controller/      # REST API endpoints
├── dto/             # Request and response payloads
├── entity/          # JPA entities & inheritance mappings
├── exception/       # Global exception handling & custom errors
├── repository/      # Spring Data JPA repositories
└── service/         # Core business logic & transaction management
```
