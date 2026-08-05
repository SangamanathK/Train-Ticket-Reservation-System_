<img width="1920" height="1080" alt="Screenshot (1)" src="https://github.com/user-attachments/assets/17611ebc-7b6e-47ec-90eb-08f33d34f691" /># 🚆 Train Ticket Reservation System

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
git clone https://github.com/SangamanathK/Train-Ticket-Reservation-System_.git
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
<img width="1920" height="1080" alt="Screenshot (1)" src="https://github.com/user-attachments/assets/0a6eff3f-8e75-422c-a494-4c14626b1316" />

2.New User Registration
<img width="1920" height="1080" alt="Screenshot (2)" src="https://github.com/user-attachments/assets/586518ce-0c18-4817-b4e0-287de6578b3d" />

3.Admin Login
<img width="1920" height="1080" alt="Screenshot (3)" src="https://github.com/user-attachments/assets/8919b35a-52a3-439f-b765-7dd9e664977f" />

4.Edit Profile
<img width="1920" height="1080" alt="Screenshot (4)" src="https://github.com/user-attachments/assets/0f757f0f-0e0e-497f-804c-98322bcfca78" />

5.Train Between Stations
<img width="1920" height="1080" alt="Screenshot (6)" src="https://github.com/user-attachments/assets/b304a236-f2df-4a3c-b5b9-042e6ccae446" />

6.Running Stations
<img width="1920" height="1080" alt="Screenshot (7)" src="https://github.com/user-attachments/assets/0deb6227-e937-46cb-9fdb-f80eb1220164" />

7.Ticket Booking Info
<img width="1920" height="1080" alt="Screenshot (12)" src="https://github.com/user-attachments/assets/a3a01f45-a770-41fc-807b-8bad433abcc9" />

8.Payment Gateway
<img width="1920" height="1080" alt="Screenshot (9)" src="https://github.com/user-attachments/assets/fefa744f-2169-469d-b5b4-5ad27cd2193d" />

9.Seat Booked
<img width="1920" height="1080" alt="Screenshot (8)" src="https://github.com/user-attachments/assets/79c39e2b-e35e-4024-902f-a6dc8abddd7f" />

10.Password Change
<img width="1920" height="1080" alt="Screenshot (5)" src="https://github.com/user-attachments/assets/ccc41747-7bac-48b8-a4c0-b7b110f098f9" />

11.Fare Enquiry
<img width="1920" height="1080" alt="fare" src="https://github.com/user-attachments/assets/a06979de-b70a-476e-a0cb-2779a24837db" />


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

Token renewal test