# ✈️ Airline Reservation System

## 📌 Project Overview

The Airline Reservation System is a console-based application developed using **Java** that simplifies airline flight and passenger management. It allows users to add, update, delete, and view flight and passenger details, as well as create and manage flight bookings.

The system uses Java Collections Framework, including **ArrayList, PriorityQueue, HashMap, and Iterator**, to efficiently manage flight information, passenger records, and booking details.

It also includes priority-based booking processing, passport number validation, future date validation, and automatic booking ID generation.

## 🎯 Objectives

- To develop a simple airline reservation management system.
- To manage flight and passenger information efficiently.
- To provide a booking system with priority-based processing.
- To validate passenger passport numbers and travel dates.
- To maintain flight-wise booking records.
- To perform CRUD operations on flights, passengers, and bookings.

## ⚙️ Features

- **Flight Management:** Add, update, delete, and display flight details.
- **Passenger Management:** Add, update, delete, and display passenger information.
- **Booking Management:** Create and update flight bookings.
- **Priority-Based Booking:** Process VIP and regular bookings according to priority.
- **Automatic Booking ID:** Generate unique-looking five-character booking IDs.
- **Passport Validation:** Validate passport numbers using regular expressions.
- **Date Validation:** Accept only valid travel dates that are not in the past.
- **Seat Management:** Update available seats when a booking is created.
- **Flight-wise Booking Display:** View bookings grouped by flight.
- **Fare Calculation:** Retrieve ticket fare from the selected flight.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** Visual Studio Code 
- **Java Concepts:** Classes, Objects, Constructors, Methods, Inheritance through Comparable, and Exception Handling
- **Collections Framework:** ArrayList, PriorityQueue, HashMap
- **Other Concepts:** Iterator, Regular Expressions, LocalDate, DateTimeFormatter

## 📚 Data Structures Used

| Data Structure | Purpose |
|---|---|
| ArrayList | Stores flight and passenger records |
| PriorityQueue | Processes bookings based on priority |
| HashMap | Groups bookings according to Flight ID |
| Iterator | Performs deletion of records |
| Comparable | Defines booking priority order |

## 🔄 System Modules

1. **Flight Module** – Manages flight ID, origin, destination, ticket price, and available seats.
2. **Passenger Module** – Manages passenger ID, name, and passport number.
3. **Booking Module** – Stores booking ID, flight details, passenger details, travel date, priority, and fare.
4. **Booking Processing Module** – Processes bookings based on priority.
5. **Validation Module** – Validates passport numbers, travel dates, and flight routes.
6. **Report Module** – Displays flight-wise booking information.

## ▶️ How to Run

**1. Save the source code**

Save the Java program as:

```text
Air.java
```

**2. Compile the program**

```bash
javac Air.java
```

**3. Run the application**

```bash
java Air
```

**4. Select an option from the menu**

```text
--- Airline Reservation System ---
1. Add Flight
2. Add Passenger
3. Add Booking
4. Process Booking
5. Update Flight
6. Update Passenger
7. Update Booking
8. Delete Flight
9. Delete Passenger
10. Display Flights
11. Display Passengers
12. Display Flightwise Bookings
0. Exit
```

## 🎓 Learning Outcomes

- Understanding Object-Oriented Programming in Java.
- Practical implementation of Java Collections Framework.
- Learning priority-based data processing.
- Implementing CRUD operations.
- Applying regular expressions for input validation.
- Working with Java Date and Time API.
- Understanding data organization and management.

## 📌 Project Type

**Java Mini Project – Airline Reservation System**
