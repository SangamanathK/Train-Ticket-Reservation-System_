# 🚆 Train Ticket Reservation System

A web-based Train Ticket Reservation System developed using Java, JSP, Servlets, JDBC, Oracle Database, and Apache Tomcat. The system allows users to search trains, check seat availability, book tickets, and manage their reservations securely.

## 📌 Features

### User Features
- User Registration and Login
- Search Trains
- View Train Schedule
- Check Seat Availability
- Fare Enquiry
- Book Tickets Online
- View Booking History
- Update Profile
- Change Password
- Secure Logout

### Admin Features
- Admin Login
- Add New Trains
- Update Train Details
- Remove Trains
- View All Trains
- Manage Profile

## 🛠 Technologies Used

### Frontend
- HTML5
- CSS3
- Bootstrap
- JavaScript

### Backend
- Java
- JSP
- Servlets
- JDBC

### Database
- Oracle Database (SQL)

### Server & Tools
- Apache Tomcat 8
- Eclipse IDE
- Git & GitHub
- Maven

## 🏗 Project Architecture
- MVC Architecture
- Session Management
- Database Connectivity using JDBC
- Authentication and Authorization

## 🚀 Installation Steps

1. Clone the repository

```bash
git clone https://github.com/SangamanathK/Train-Ticket-Reservation-System.git
```

2. Configure Oracle Database.

3. Create database user:

```sql
CREATE USER RESERVATION IDENTIFIED BY MANAGER;
GRANT DBA TO RESERVATION;
```

4. Update `application.properties`:

```properties
username=RESERVATION
password=MANAGER
driverName=oracle.jdbc.driver.OracleDriver
connectionString=jdbc:oracle:thin:@//localhost:1522/orclpdb
```

5. Run the project on Apache Tomcat Server.

6. Open:

```
http://localhost:8081/TrainBook
```

## 📸 Screenshots
1.Login Page
<img width="1918" height="962" alt="Screenshot 2026-07-08 133449" src="https://github.com/user-attachments/assets/017c5333-bb4a-4fd9-a0be-2d803a4c554a" />

2.New User Registration
<img width="1918" height="968" alt="Screenshot 2026-07-08 133548" src="https://github.com/user-attachments/assets/414f19ba-7aef-4966-8a4e-60c5a926bbf3" />

3.Admin Login
<img width="1918" height="966" alt="Screenshot 2026-07-08 133612" src="https://github.com/user-attachments/assets/370620b5-3cf2-4c2b-beda-1f9433ae29f6" />

4.Profile Update
<img width="1918" height="963" alt="Screenshot 2026-07-08 133730" src="https://github.com/user-attachments/assets/b44f952c-3b43-4c09-9c66-fce20d59cad0" />

5.Train Between Stations
<img width="1918" height="962" alt="Screenshot 2026-07-08 133800" src="https://github.com/user-attachments/assets/fdd8db28-1c06-4bfd-ba08-ee95437a02b2" />

6.Running Stations
<img width="1918" height="971" alt="Screenshot 2026-07-08 133851" src="https://github.com/user-attachments/assets/52d8f0ab-9df4-4443-8db0-4ef154e5ee5e" />

7.Ticket Booking Info
<img width="1918" height="971" alt="Screenshot 2026-07-08 133937" src="https://github.com/user-attachments/assets/67fc4069-1d69-4354-968d-3fb082c402f1" />

8.Payment GateWay
<img width="1918" height="966" alt="Screenshot 2026-07-08 134005" src="https://github.com/user-attachments/assets/483682fb-ba47-4ffb-8ac6-35759a36c9b0" />

9.Add Trains
<img width="1000" height="562" alt="addtrains" src="https://github.com/user-attachments/assets/7104c64a-077e-4d77-9b59-7cf15e1526f0" />

10.Seat Booked
<img width="947" height="501" alt="SeatBooked" src="https://github.com/user-attachments/assets/25ff20a3-ed7c-4a60-ad9f-ad5d084c5099" />

11.Password Change
<img width="1000" height="562" alt="passwordchange" src="https://github.com/user-attachments/assets/67d01471-26ae-438d-b8c7-5e845273ac1b" />

12.History
<img width="946" height="447" alt="History" src="https://github.com/user-attachments/assets/6663ba95-accd-45dd-ab97-239e5ddbe53d" />

13.Fare Enquiry
<img width="1000" height="562" alt="fareenquiry" src="https://github.com/user-attachments/assets/8b26c98c-dbba-425e-b29a-490a1b43af64" />

14.Add Trains
<img width="1000" height="562" alt="addtrains" src="https://github.com/user-attachments/assets/7104c64a-077e-4d77-9b59-7cf15e1526f0" />

## 👨‍💻 Developer

**Sangamanath Kambar**

- GitHub: https://github.com/SangamanathK
- LinkedIn: https://www.linkedin.com/in/sangamanath-kambar01/

## ⭐ Future Enhancements

- Email Notifications
- PNR Status Tracking
- Live Train Status API Integration
- QR Code Ticket Generation
- Online Payment Integration
- Responsive Mobile Design
