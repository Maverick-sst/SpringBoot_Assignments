# 🚖 RideShare Backend API

A robust RESTful backend for a Ride Booking application built with **Spring Boot 3.4** and **MongoDB**. This system handles user authentication (JWT), ride lifecycle management (Request → Accept → Complete), and role-based access control for Passengers and Drivers.

---

## 🛠️ Tech Stack

* **Language:** Java 21
* **Framework:** Spring Boot 3.4.0 (Web, Security, Data MongoDB, Validation)
* **Database:** MongoDB (Atlas Cloud / Local)
* **Security:** Spring Security + JWT (JSON Web Tokens)
* **Build Tool:** Maven

---

## 🏗️ Architecture & Design Decisions

### 1. Separation of Concerns (Role-Based Controllers)
Instead of a generic `RideController`, we split endpoints into `PassengerController` and `DriverController`.
* **Why:** This makes security configuration explicit. We can lock down `/api/v1/driver/**` to `ROLE_DRIVER` only, ensuring a passenger can never accidentally "accept" a ride.

### 2. DTO Pattern (Data Transfer Objects)
We do not expose Database Entities (`User`, `Ride`) directly to the API.
* **Why:**
    * **Security:** Prevents users from sending fields they shouldn't (e.g., a user sending `driverId` to assign their own driver).
    * **Validation:** Allows us to use `@NotBlank` and `@Size` annotations on inputs without cluttering the database model.

### 3. Smart Service Layer (ID Resolution)
The JWT token only contains the `username`. In `RideService`, we explicitly look up the user in the database to get their real MongoDB `ObjectId`.
* **Why:** Storing simple usernames is fragile. By fetching the real `_id`, we ensure relational integrity in the database (linking a Ride to a specific User Document ID), which prevents null references and ensures data consistency.

### 4. Global Exception Handling
We implemented a `GlobalExceptionHandler` using `@ControllerAdvice`.
* **Why:** Instead of crashing with a 500 stack trace when a user is not found, the API returns a clean JSON error response (e.g., `404 Not Found` with a message "Ride not available").

---

## 🔌 API Documentation

### 🔐 Authentication
**Base URL:** `/api/auth`

| Method | Endpoint | Description | Request Body | Auth Required |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/register` | Register a new user or driver | `{ "username": "...", "password": "...", "role": "ROLE_USER" }` | ❌ No |
| `POST` | `/login` | Authenticate and get JWT | `{ "username": "...", "password": "..." }` | ❌ No |

### 👤 Passenger Endpoints (Role: USER)
**Base URL:** `/api/v1/user/rides`

| Method | Endpoint | Description | Body / Params | Auth Required |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/` | Request a new ride | `{ "pickupLocation": "A", "dropLocation": "B" }` | ✅ Yes (User) |
| `GET` | `/` | View my ride history | N/A | ✅ Yes (User) |

### 🚗 Driver Endpoints (Role: DRIVER)
**Base URL:** `/api/v1/driver/rides`

| Method | Endpoint | Description | Body / Params | Auth Required |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/requests` | View all pending rides | N/A | ✅ Yes (Driver) |
| `POST` | `/{id}/accept` | Accept a requested ride | Path Variable: `id` | ✅ Yes (Driver) |
| `POST` | `/{id}/complete` | Mark a ride as finished | Path Variable: `id` | ✅ Yes (Driver) |

---

## 📂 Project Structure

```text
src/main/java/com/example/RideBooking
│
├── config/              # Security configurations (JWT Filter, CORS, Role Rules)
├── controller/          # API Layer (PassengerController, DriverController, AuthController)
├── dto/                 # Data Transfer Objects (RideRequest, RideResponse)
├── model/               # MongoDB Entities (User, Ride)
├── repository/          # Database Interfaces (MongoRepository)
├── service/             # Business Logic (RideService, AuthService)
├── util/                # Helper classes (JwtUtil)
└── exception/           # Global Error Handling
```
## Postman Collection
**https://mohammed-rehan-s-team.postman.co/workspace/SpringBoot-101~437c1c44-0cdb-4760-85ba-4277aa6ff95d/collection/47884007-84f3122e-4ac1-4f87-b553-338422d86fdb?action=share&creator=47884007**
