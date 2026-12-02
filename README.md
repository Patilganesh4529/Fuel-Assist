# ⛽ Fuel Assist

### GPS-Based Smart Fuel Assistance and Emergency Petrol Delivery System for Two-Wheeler Riders

\<p align="center">   \*\*Smart Fuel Assistance • GPS Navigation • Emergency Delivery\*\* \</p>

---

## 📌 About the Project

**Fuel Assist** is a web-based application developed to help two-wheeler riders who run out of fuel while travelling.

The application allows users to request emergency fuel delivery by sharing their current GPS location. The system identifies the nearest available fuel provider and allows administrators to manage emergency requests, providers, deliveries, and payments.

The main goal is to reduce the difficulties faced by riders during unexpected fuel shortages and provide a convenient emergency fuel assistance service.

## 🎯 Project Objectives

- Provide emergency fuel assistance to stranded two-wheeler riders.
- Identify nearby petrol bunks using GPS technology.
- Automatically assign the nearest available fuel provider.
- Allow users to view delivery information.
- Manage users, providers, requests, and payments through an admin dashboard.
- Maintain organized records of emergency requests and deliveries.

## ✨ Key Features

### 👤 1. User Module

- User registration and login.
- Personalized user dashboard.
- View and update profile information.
- Find nearby petrol bunks.
- Submit emergency fuel requests.
- View assigned fuel provider details.
- Check delivery status.
- View payment history.

### 🛠️ 2. Admin Module

- Admin login.
- Admin dashboard with system statistics.
- Manage registered users.
- Add, update, and delete petrol bunk details.
- Manage fuel providers.
- Approve or reject emergency fuel requests.
- Manage delivery information.
- Update payment statuses.

### 📍 3. GPS and Location Module

- Detect user's current location.
- Display nearby petrol bunks on an interactive map.
- Calculate distance between locations.
- Identify the nearest available fuel provider using GPS coordinates.
- Display provider location and Google Maps directions.

### 🚚 4. Emergency Fuel Delivery Module

- Submit emergency fuel requests.
- Automatically assign the nearest available provider when the admin approves a request.
- Maintain delivery information.
- Update delivery status to IN_PROGRESS and COMPLETED.
- Automatically make the provider available again after delivery completion.

### 💳 5. Payment Module

- Maintain payment records.
- View payment history.
- Update payment status.
- Support demonstration payment status management.

**Note:** Payment functionality is simulated for academic demonstration. No real financial transactions are processed.

## 🧰 Technologies Used

| Technology      | Purpose                         |
| --------------- | ------------------------------- |
| Java 21         | Backend programming             |
| Spring Boot     | Backend development             |
| Spring Data JPA | Database operations             |
| MySQL           | Relational database             |
| HTML5           | Frontend structure              |
| CSS3            | Styling and layout              |
| JavaScript      | Frontend functionality          |
| Leaflet.js      | Interactive maps                |
| OpenStreetMap   | Map data                        |
| Maven           | Dependency and build management |
| Git             | Version control                 |
| GitHub          | Source code hosting             |
| VS Code         | Development environment         |

---

## 🏗️ System Architecture

The application follows a layered architecture.

```text
             USER / ADMIN
                  |
                  v
          FRONTEND INTERFACE
          HTML + CSS + JS
                  |
                  v
          SPRING BOOT BACKEND
                  |
        +---------+---------+
        |         |         |
        v         v         v
   CONTROLLER  SERVICE   REST APIs
   LAYER       LOGIC     (HTTP)
        |                   |
        +---------+---------+
                  |
                  v
           REPOSITORY LAYER
            Spring Data JPA
                  |
                  v
             MYSQL DATABASE
```

## 📂 Project Folder Structure

```text
Fuel-Assist/
│
├── .mvn/
│   └── wrapper/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── fuelassist/
│   │   │           └── fuel_assist/
│   │   │               ├── config/
│   │   │               ├── controller/
│   │   │               ├── dto/
│   │   │               ├── entity/
│   │   │               └── repository/
│   │   │
│   │   └── resources/
│   │       └── static/
│   │
│   └── test/
│
├── screenshots/
│
├── .gitignore
├── .gitattributes
├── Maven Wrapper
├── pom.xml
└── README.md
```

---

## ⚙️ Installation and Setup

### Prerequisites

Install the following software:

- Java JDK 21
- MySQL Server
- MySQL Workbench
- Git
- Visual Studio Code (recommended)

### Step 1: Clone the Repository

```bash
git clone https://github.com/Patilganesh4529/Fuel-Assist.git
```

### Step 2: Open the Project Folder

```bash
cd Fuel-Assist
```

### Step 3: Create the MySQL Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE fuel_assist;
```

### Step 4: Configure Database Credentials

The project uses an environment variable for the MySQL password.

Open PowerShell and execute:

```powershell
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

Replace `YOUR_MYSQL_PASSWORD` with your own local MySQL password.

Check that `src/main/resources/application.properties` contains:

```properties
spring.application.name=fuel-assist
server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/fuel_assist
spring.datasource.username=root
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

### Step 5: Run the Application

In the project terminal, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

Wait until Spring Boot starts successfully.

### Step 6: Open the Application

Open your browser and visit:

[**http://localhost:8080/**](http://localhost:8080/)

---

## 🔄 Application Workflow

1. A new user registers and logs into Fuel Assist.
2. The user accesses the dashboard.
3. The user checks nearby petrol bunks or submits an emergency fuel request.
4. The admin reviews the emergency request.
5. When approved, the system identifies the nearest available fuel provider with valid GPS coordinates.
6. The system automatically assigns the provider and creates a delivery record.
7. The provider's availability changes to unavailable.
8. Delivery status can be updated to IN_PROGRESS and COMPLETED.
9. After completion, the provider becomes available again.
10. The user can view delivery details and payment records.

---

## 🔗 GitHub Repository

**Project Repository:**
[https://github.com/Patilganesh4529/Fuel-Assist](https://github.com/Patilganesh4529/Fuel-Assist)

**Developer GitHub Profile:**
[https://github.com/Patilganesh4529](https://github.com/Patilganesh4529)

---

## 🚀 Future Enhancements

- Secure authentication and role-based authorization.
- Dedicated fuel provider login and dashboard.
- Real-time provider GPS tracking.
- Online payment gateway integration.
- SMS and email notifications.
- Mobile application development.
- Emergency request notifications.
- Deployment to a cloud hosting platform.

---

## 🔐 Project Limitations and Security Notes

- This project is developed for academic demonstration.
- Frontend session checks are not a replacement for secure backend authentication and authorization.
- Real payment gateway integration is not included.
- Provider GPS coordinates represent registered locations, not continuous live tracking.
- Leaflet and OpenStreetMap require internet access for map display.
- Database passwords and other credentials must be configured locally and must never be committed to GitHub.

---

## 👨‍💻 Developer

**GitHub:** [Patilganesh4529](https://github.com/Patilganesh4529)

**Project Title:** Fuel Assist – GPS-Based Smart Fuel Assistance and Emergency Petrol Delivery System for Two-Wheeler Riders

---

⭐ If you find this project interesting, consider giving the repository a star!
