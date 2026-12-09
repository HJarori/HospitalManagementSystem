# Smart Hospital Appointment Management System

## Project Overview
The Smart Hospital Appointment Management System is a console-based Java application developed using Core Java. It helps hospital staff manage doctor information, search patients, book and cancel appointments, and generate hospital analytics reports.

## Features

### Module 1: Doctor and Patient Management
- Display all available doctors.
- Search doctors by specialization.
- Search patients using Patient ID.
- Filter doctors with consultation fees above ₹600.
- Sort doctors by consultation fees.

### Module 2: Appointment Booking and Management
- Book appointments using Patient ID and Doctor ID.
- Automatically calculate consultation fees.
- Generate unique appointment IDs.
- Search appointments by ID.
- Display all appointments.
- Cancel appointments.
- Display today's appointments.
- Prevent duplicate bookings for the same doctor, date, and time.

### Module 3: Hospital Analytics and Async Reports
- Calculate total appointments.
- Count booked and cancelled appointments.
- Calculate revenue from booked appointments.
- Identify the doctor with the highest number of appointments.
- Group appointments by doctor.
- Generate reports using asynchronous programming.

## Technologies Used
- Java
- Core Java
- Java Records
- Stream API
- Collections Framework
- Optional
- Java Date and Time API
- Lambda Expressions
- Functional Interfaces
- ExecutorService
- CompletableFuture

## Project Structure

```text
src/
└── hospital/
    ├── app/
    │   └── Main.java
    ├── data/
    │   └── HospitalData.java
    ├── model/
    │   ├── Doctor.java
    │   ├── Patient.java
    │   ├── Appointment.java
    │   ├── AppointmentStatus.java
    │   ├── Booked.java
    │   └── Cancelled.java
    └── service/
        ├── DoctorPatientService.java
        ├── AppointmentService.java
        └── AnalyticsService.java
```

## Requirements
- JDK 21 or later
- Visual Studio Code (recommended)
- Extension Pack for Java in VS Code

## How to Run

1. Clone or download this repository.
2. Open the project folder in Visual Studio Code.
3. Make sure JDK 21 or later is installed.
4. Open `src/hospital/app/Main.java`.
5. Click the **Run** button above the `main()` method.
6. Use the console menu to interact with the application.

## Application Menu

1. Display All Doctors
2. Search Doctor By Specialization
3. Search Patient By ID
4. Book Appointment
5. Display All Appointments
6. Search Appointment By ID
7. Cancel Appointment
8. Display Today's Appointments
9. Generate Hospital Report
10. Generate Async Report
11. Exit

## Sample Doctor Records

| ID | Doctor Name | Specialization | Fee |
|---|---|---|---:|
| 101 | Dr. Amit | Cardiologist | ₹800 |
| 102 | Dr. Priya | Dermatologist | ₹600 |
| 103 | Dr. Rahul | Neurologist | ₹1000 |
| 104 | Dr. Neha | Dentist | ₹500 |
| 105 | Dr. Karan | Orthopedic | ₹700 |

## Important Note
This project currently stores appointment information in memory using Java collections. Appointment records are not permanently saved and will be cleared when the application is restarted.

## Author
Developed as part of the Core Java practical assessment.