# Transportation System

A Java/Kotlin desktop application for managing a transportation service — handling passengers, employees, vehicles, and user accounts through a role-based interface.

---

## Features

- **User Authentication** — role-based login for passengers and employees
- **Passenger Management** — register passengers with ticket class and flight destination
- **Employee Management** — manage staff records with ID credentials
- **Vehicle Management** — track fleet vehicles with seat capacity and license plates
- **Flat-file Persistence** — all data stored in plain `.txt` files (no database required)

---

## Tech Stack

| Component | Technology |
|-----------|------------|
| Language | Java / Kotlin |
| Runtime | KotlinJavaRuntime |
| Storage | Plain text files (`.txt`) |
| IDE | IntelliJ IDEA |

---

## Project Structure

```
Transportation_System/
├── src/
│   └── main/              # Application source files
├── employees.txt          # Employee records (name, ID)
├── passengers.txt         # Passenger records (name, ID, class, flight, credentials)
├── users.txt              # User accounts (username, email, password, role)
├── vehicle.txt            # Vehicle fleet (type, capacity, plate)
├── Transportation_System.iml  # IntelliJ module file
└── .gitignore
```

---

## Data Format

### `employees.txt`
```
Name,EmployeeID
```

### `passengers.txt`
```
Name,PassengerID,TicketClass,Destination,Username,Password
```
Ticket classes: `Economy`, `FirstClass`

### `users.txt`
```
Username,Email,Password,Role
```
Roles: `Employee`, `passenger`

### `vehicle.txt`
```
VehicleType,Capacity,LicensePlate
```
Vehicle types: `Bus`, `minibus`, `Limousine`

---

## Prerequisites

- **Java JDK 8+**
- **Kotlin runtime** (KotlinJavaRuntime) — add as a library in IntelliJ
- **IntelliJ IDEA** (recommended)

---

## Setup & Running

### 1. Clone the repository

```bash
git clone <repository-url>
cd Transportation_System
```

### 2. Open in IntelliJ IDEA

Open the project folder in IntelliJ IDEA. The `.iml` module file will be picked up automatically.

### 3. Add Kotlin runtime

Under **File → Project Structure → Libraries**, add the `KotlinJavaRuntime` JAR if not already detected.

### 4. Run

Execute the main application class from IntelliJ IDEA or build and run via the command line.

---

## User Roles

| Role | Access |
|------|--------|
| `Employee` | Staff operations and management views |
| `passenger` | Booking and personal ticket information |

---

## Notes

- Passwords are stored in plain text in the current version — consider hashing them before deploying.
- Data files are read/written directly; ensure the working directory is set to the project root when running.
- The `.gitignore` covers IntelliJ IDEA, Eclipse, NetBeans, VS Code, and macOS artifacts.
