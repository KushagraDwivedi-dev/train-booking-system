# Train Booking System

A console-based train booking application built in core Java. Users can register, log in, search for trains, book and cancel tickets, and view their bookings. Data is stored in memory, so it resets when the program closes.

## Features
- Register a new account, log in and log out
- View all available trains
- Search trains by source and destination
- Book tickets (checks seat availability)
- View your booked tickets
- Cancel a ticket (seats are added back to the train)

## Concepts Used
- **Collections framework:** `HashMap` for storing users by username, `ArrayList` for trains and tickets
- **Iterator:** safe removal of a ticket while cancelling
- **OOP:** encapsulation (private fields with getters and setters), separate classes for data and logic, `toString()` overriding
- **static variable:** a counter that gives every ticket a unique ID

## Project Structure
| Class | Purpose |
|---|---|
| `IRCTCAPP` | Main class. Shows the menus and reads user input |
| `UserService` | Register, login, logout and current user handling |
| `BookingService` | Search, book, view and cancel tickets |
| `Train` | Train details and seat booking/cancelling logic |
| `User` | User details |
| `Ticket` | Ticket details with an auto-generated ID |

## How to Run
1. Clone the repository:
   ```
   git clone https://github.com/KushagraDwivedi-dev/train-booking-system.git
   ```
2. Open the project in IntelliJ IDEA.
3. Run the `IRCTCAPP` class.
4. Follow the menu in the console.

## Future Improvements
- Exception handling with custom exceptions
- Multithreading for handling concurrent bookings
- Database support using JDBC
