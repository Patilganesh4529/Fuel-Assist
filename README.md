# ⛽ Fuel Assist
### GPS-Based Smart Fuel Assistance and Emergency Petrol Delivery System for Two-Wheeler Riders

## 📌 About the Project

Fuel Assist is a web-based application designed to help two-wheeler riders who run out of fuel while travelling. It allows users to submit emergency fuel requests using their current GPS location and helps administrators assign the nearest available fuel provider.

The system simplifies emergency fuel delivery through GPS-based location services, automatic provider assignment, delivery tracking, and payment management.

## 🎯 Objectives

- Provide emergency fuel assistance to stranded two-wheeler riders.
- Identify nearby petrol bunks using GPS.
- Automatically assign the nearest available fuel provider.
- Allow users to track delivery information.
- Provide an administration dashboard to manage the system.
- Maintain user, request, delivery, and payment records.

## ✨ Features

### 👤 User Module
- User registration and login.
- User dashboard.
- Update personal profile.
- View nearby petrol bunks on a map.
- Submit emergency fuel requests.
- View assigned fuel provider details.
- View delivery status.
- View payment history.

### 🛠️ Admin Module
- Admin login.
- Admin dashboard with system statistics.
- Manage registered users.
- Add, update, and delete petrol bunk details.
- Manage fuel providers.
- Approve or reject emergency requests.
- Manage delivery status.
- Manage payment records.

### 📍 GPS and Location Module
- Detect the user's current location.
- Display nearby petrol bunks on a map.
- Calculate distances between locations.
- Automatically identify the nearest available fuel provider with valid GPS coordinates.
- Display provider location and Google Maps directions.

### 🚚 Emergency Delivery Module
- Create emergency fuel requests.
- Automatically assign the nearest available provider when a request is approved.
- Track assigned delivery information.
- Update delivery status.
- Make the provider available again after delivery completion.

### 💳 Payment Module
- Maintain payment records.
- View payment history.
- Update payment status.
- Support demo payment status management.

**Note:** Payments are simulated for this academic project. No real money is collected.

## 🧰 Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| MySQL | Database |
| HTML5 | Frontend structure |
| CSS3 | Frontend styling |
| JavaScript | Frontend functionality |
| Leaflet.js | Interactive maps |
| OpenStreetMap | Map data |
| Maven | Project build management |
| Git and GitHub | Version control |

## 🏗️ Project Architecture

The project follows a layered architecture:

1. **Frontend:** HTML, CSS and JavaScript pages.
2. **Controller Layer:** Handles HTTP requests and responses.
3. **Entity Layer:** Defines database entities.
4. **Repository Layer:** Performs database operations using Spring Data JPA.
5. **Database Layer:** Stores application information in MySQL.

## 📂 Project Structure

```text
Fuel-Assist/
│
├── src/
│   ├── main/
│   │   ├── java/com/fuelassist/fuel_assist/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── repository/
│   │   │   └── FuelAssistApplication.java
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites

Install the following:

- Java JDK 21
- MySQL Server
- MySQL Workbench
- Git
- Visual Studio Code (recommended)

### Step 1: Clone the Repository

```bash
git clone https://github.com/Patilganesh4529/Fuel-Assist.git
```

### Step 2: Open the Project

```bash
cd Fuel-Assist
```

Open the folder in Visual Studio Code.

### Step 3: Create the Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE fuel_assist;
```

### Step 4: Configure Database Credentials

The application uses environment variables for the database password.

In Windows PowerShell, execute:

```powershell
$env:DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
```

Ensure that `application.properties` contains the correct MySQL configuration.

### Step 5: Run the Application

In the project terminal, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 6: Open the Application

Open your browser and visit:

```text
http://localhost:8080/
```

## 🔄 Application Workflow

1. User registers and logs into Fuel Assist.
2. User accesses the dashboard.
3. User checks nearby petrol bunks or submits an emergency fuel request.
4. Admin reviews the emergency request.
5. When approved, the system identifies and assigns the nearest available fuel provider.
6. The provider's availability is updated.
7. The delivery status can be updated to IN_PROGRESS and COMPLETED.
8. Once delivery is completed, the provider becomes available again.
9. The user can view delivery details and payment records.

## 🔐 Important Notes

- This is an academic demonstration project.
- Login and frontend session handling are demonstration-level implementations, not production-grade authentication.
- Real payment gateway integration is not included.
- Provider GPS coordinates are stored locations, not live GPS tracking.
- Leaflet and OpenStreetMap require an internet connection for map display.

## 🚀 Future Enhancements

- Secure authentication and role-based authorization.
- Dedicated fuel provider login and dashboard.
- Real-time provider GPS tracking.
- Online payment gateway integration.
- SMS and email notifications.
- Mobile application development.
- Emergency request notifications.

## 👨‍💻 Developer

**GitHub:** [Patilganesh4529](https://github.com/Patilganesh4529)

**Project:** Fuel Assist – GPS-Based Smart Fuel Assistance and Emergency Petrol Delivery System for Two-Wheeler Riders

---

⭐ If you find this project interesting, consider giving the repository a star!