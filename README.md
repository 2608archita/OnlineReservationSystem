# 🚆 Online Reservation System (Java)

A simple desktop-based train reservation system built using Java. This project demonstrates core concepts like GUI forms, file handling, and basic database simulation.

## 📌 Features

- User login system  
- Train search functionality  
- Ticket reservation  
- Ticket cancellation  
- Dashboard for navigation  
- Data stored locally using file handling  

## 🧱 Project Structure
 ```bash
OnlineReservationSystem/
│
├── src/com/reservation/
│ ├── Main.java
│ ├── LoginForm.java
│ ├── DashboardForm.java
│ ├── ReservationForm.java
│ ├── CancellationForm.java
│ ├── SearchTicketForm.java
│ ├── Reservation.java
│ ├── Train.java
│ ├── User.java
│ ├── Database.java
│
├── database.dat
   ```

## ⚙️ Technologies Used

- Java (Core + Swing)
- File Handling
- Object-Oriented Programming (OOP)

## ▶️ How to Run

1. Download or clone the project  
2. Open in any Java IDE (IntelliJ / Eclipse / NetBeans)  
3. Make sure JDK is installed  
4. Run:
 ```bash
   Main.java
 ```

## 🔐 Data Storage

- Uses `database.dat` file  
- No external database required  
- All operations are file-based  

## 📷 Application Flow

- Login Screen → Enter credentials  
- Dashboard → Choose action  
- Reservation Form → Book tickets  
- Cancellation Form → Cancel tickets  

## 🚧 Limitations

- No real database (file-based only)  
- No password encryption  
- Basic UI design  
- No multi-user/concurrent handling  

## 💡 Future Improvements

- Add MySQL or MongoDB integration  
- Implement password hashing  
- Improve UI/UX  
- Add seat availability system  
- Create admin panel  
