# 🏋️ Smart Gym Management System

A Java-based **Smart Gym Management System** designed to simplify gym operations through object-oriented programming. The application provides a console-based interface for managing gym administrators, trainers, members, memberships, payments, workout records, and fitness progress.

Built using **Core Java**, this project demonstrates the practical implementation of Object-Oriented Programming (OOP) concepts, Java interfaces, exception handling, collections, serialization, and file handling.

---

## 📌 Project Overview

The Smart Gym Management System provides separate functionalities for three types of users:

- **Admin:** Manages gym members, memberships, trainers, and system reports.
- **Trainer:** Views assigned members, creates workout plans, tracks progress, and manages schedules.
- **Member:** Logs workouts, views workout history, accesses progress reports, and views trainer information.

The application uses file-based storage to maintain user information, membership records, trainer details, and workout history between executions.

## ✨ Features

### 1. Admin Management
- Admin authentication and access.
- Create and manage gym memberships.
- Register new trainers.
- View registered members.
- Generate system reports.
- Monitor active memberships and system statistics.

### 2. Member Management
- Member registration through the admin.
- Membership plan creation.
- Membership validity tracking.
- Record member age and weight.
- Update fitness metrics.
- Access personalized member dashboards.

### 3. Trainer Management
- Trainer registration and authentication.
- Store trainer certifications.
- Assign members to trainers.
- Create workout plans.
- Define workout exercises, sets, and repetitions.
- Manage trainer schedules.
- Track trainer-related metrics.

### 4. Workout Management
- Log workouts with exercise names and duration.
- Record calories burned.
- Maintain workout history.
- Create customized workout plans.
- Store workout timestamps.

### 5. Progress Tracking
- Generate weekly progress reports.
- Generate reports for custom time periods.
- Calculate total workouts.
- Track calories burned.
- Display average calories burned per workout.
- Monitor available fitness metrics such as weight and BMI.

### 6. Membership and Payment Management
- Support different membership plans.
- Manage membership duration and pricing.
- Process membership payments.
- Maintain payment history.
- Renew memberships.
- Validate membership status.

### 7. Exception Handling and Data Persistence
- Custom exceptions for unauthorized access.
- Custom exceptions for invalid membership operations.
- Handle invalid user input.
- Save and load user information using Java serialization.
- Store member, trainer, and workout records using text files.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core application development |
| OOP | Application architecture |
| Java Collections | Managing users, members, trainers, and workouts |
| Java Interfaces | Payment, scheduling, and progress tracking |
| Java Exception Handling | Handling application errors |
| Java File I/O | Reading and writing application data |
| Java Serialization | Persistent user data storage |
| VS Code | Development environment |
| Git & GitHub | Version control and project hosting |

---

## 🧩 Object-Oriented Programming Concepts Implemented

One of the primary objectives of this project is to demonstrate the practical application of OOP concepts.

### 1. Encapsulation
Classes such as `Member`, `Trainer`, `Membership`, and `Workout` use private fields and public methods to manage access to their data.

### 2. Inheritance
The abstract `User` class acts as the parent class for:
- `Admin`
- `Member`
- `Trainer`

This promotes code reusability and establishes a common structure for different user types.

### 3. Polymorphism
Method overriding is implemented through methods such as:
- `displayDashboard()`
- `hasPermission()`
- `trackProgress()`

Method overloading is also demonstrated through multiple constructors and workout logging methods.

### 4. Abstraction
The abstract `User` class defines common user functionality while requiring subclasses to implement their own dashboard and permission logic.

### 5. Interfaces
The project implements multiple interfaces:

- `PaymentProcessor` – Defines payment processing functionality.
- `Trackable` – Provides progress tracking and fitness metrics.
- `Schedulable` – Defines scheduling operations.

### 6. Exception Handling
Custom exception classes are implemented:

- `UnauthorizedAccessException`
- `InvalidMembershipException`

These help handle invalid login attempts and membership-related errors.

### 7. Nested and Inner Classes
- `Membership.PlanDetails` – Static nested class for membership plan information.
- `Workout.Exercise` – Inner class representing exercises within a workout.

### 8. Collections and Wrapper Classes
- `HashMap` for user and member management.
- `ArrayList` for workout history and certifications.
- `List` and `Map` interfaces for flexible data management.
- Wrapper classes such as `Double` and `Integer` for nullable fitness metrics.

### 9. File Handling and Serialization
The application uses:
- `ObjectInputStream` and `ObjectOutputStream` for serialized user data.
- `BufferedReader` and `FileReader` for loading records.
- `PrintWriter` and `FileWriter` for saving records.

---

## 📂 Project Structure

```text
Smart-Gym-Management-System/
│
├── gym/
│   └── management/
│       ├── Admin.java
│       ├── Equipment.java
│       ├── GymManagementSystem.java
│       ├── InvalidMembershipException.java
│       ├── Member.java
│       ├── Membership.java
│       ├── PaymentProcessor.java
│       ├── ProgressReport.java
│       ├── Schedulable.java
│       ├── Trackable.java
│       ├── Trainer.java
│       ├── UnauthorizedAccessException.java
│       ├── User.java
│       └── Workout.java
│
├── gym_users.dat
├── members.txt
├── trainers.txt
├── workouts.txt
│
└── README.md
```

---

## ⚙️ Installation and Execution

### Prerequisites

- Java Development Kit (JDK 8 or above).
- Visual Studio Code or another Java-compatible IDE.
- Java extension pack for VS Code (recommended).

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

### Step 2: Navigate to the Project Directory

Open the repository folder in VS Code.

Ensure that the `gym` directory is in the project root.

### Step 3: Compile the Java Files

Open the terminal in the project root and execute:

```bash
javac -d out gym/management/*.java
```

### Step 4: Run the Application

```bash
java -cp out gym.management.GymManagementSystem
```

### Step 5: Login

On a fresh installation, the system creates a default administrator account.

**Default Admin Credentials:**

```text
User ID: admin001
Password: admin123
```

The administrator can register trainers and members through the application.

---

## 💾 Data Storage

The application uses local files for data persistence.

| File | Purpose |
|---|---|
| `gym_users.dat` | Serialized user information |
| `members.txt` | Member information |
| `trainers.txt` | Trainer information |
| `workouts.txt` | Workout records |
| `trainer.txt` | Additional trainer-related data |

Data is saved during application shutdown and, for serialized user information, during logout.

**Note:** This is a local file-based application and does not currently use an external database.

---

## 🚀 Future Enhancements

The system can be extended with additional functionality, including:

- Integration with MySQL or PostgreSQL.
- GUI development using JavaFX or Swing.
- Secure password hashing and improved authentication.
- Automated BMI calculation using height and weight.
- Advanced trainer-member assignment functionality.
- Equipment availability and maintenance management.
- Interactive fitness analytics and graphical progress reports.
- Online payment gateway integration.
- Improved input validation and data integrity.

---

## 🎯 Learning Outcomes

Through this project, the following concepts are demonstrated:

- Designing modular applications using Java.
- Implementing object-oriented programming principles.
- Working with abstract classes and interfaces.
- Using inheritance and polymorphism in practical scenarios.
- Managing application data using Java Collections.
- Implementing custom exception handling.
- Working with file I/O and object serialization.
- Structuring a multi-class Java application.

---

## 👩‍💻 Project Information

**Project Name:** Smart Gym Management System

**Programming Language:** Java

**Project Type:** Console-Based Application

**Domain:** Gym and Fitness Management

**Core Focus:** Object-Oriented Programming and Java Application Development

---

*Developed as a Java OOP project to demonstrate practical software development, object-oriented design, and application-level data management.*
