# Internship-Task15

# 🎟️ Java Developer Internship – Task 15  
## Multithreading – Ticket Booking Simulation

## 📌 Project Objective
The objective of this task is to simulate a **ticket booking system** using Java **multithreading**.  
Multiple users (threads) attempt to book tickets concurrently, demonstrating a **race condition** and its resolution using `synchronized`.


## 🛠 Tools Used
- **Language:** Java  
- **IDE:** IntelliJ IDEA / Eclipse  
- **Concepts:** Threads, Synchronization, Concurrency  
- **JDK Version:** Java 17 / Java 21  


## 📂 Project Structure
Java-Internship-Task-15
│
├── src
│ ├── TicketCounter.java
│ ├── BookingThread.java
│ └── TicketBookingApp.java
│
└── README.md


## 🧩 Features Implemented
- Created multiple threads representing users booking tickets
- Used a shared resource (`TicketCounter`)
- Demonstrated race condition without synchronization
- Fixed concurrency issue using `synchronized`
- Implemented thread-safe booking logic
- Used `Thread.sleep()` to simulate real booking delay
- Printed clear booking logs
- Explained thread lifecycle and synchronization


## ▶️ How to Run the Program

Compile and run:

        ```bash
        javac TicketCounter.java BookingThread.java TicketBookingApp.java
        java TicketBookingApp
        
❌ Race Condition (Without synchronized)

When multiple threads access the shared ticket counter simultaneously, incorrect results may occur:

Example:

Akshu successfully booked 3 ticket(s)

Remaining tickets: 2

Riya successfully booked 2 ticket(s)

Remaining tickets: 0

Anu successfully booked 2 ticket(s)

Remaining tickets: -2   ❌

This happens due to concurrent access to shared data.

## ✅ Thread-Safe Execution (With synchronized)

After applying synchronized to the booking method:

synchronized void bookTicket(...)

Correct Output:

Akshu successfully booked 3 ticket(s)

Remaining tickets: 2

Riya successfully booked 2 ticket(s)

Remaining tickets: 0

Sorry Anu, not enough tickets available.

✔ No negative tickets

✔ No double booking

✔ Proper synchronization

## 🧠 Key Concepts Demonstrated

🔹 Multithreading

Executing multiple threads concurrently within a program.

🔹 Race Condition

Occurs when multiple threads access shared data simultaneously causing inconsistent results.

🔹 synchronized Keyword

Ensures only one thread accesses critical code at a time.

🔹 Thread Lifecycle

New → Runnable → Running → Blocked/Waiting → Terminated

🔹 Deadlock

Occurs when two threads wait indefinitely for each other's locks.

🎯 Learning Outcomes

Understood how multithreading works in Java

Identified race conditions

Implemented thread-safe logic

Learned synchronization techniques

Simulated real-world concurrent system
