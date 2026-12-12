# Emergency Resource Matcher (Java)

A terminal-based Java application that connects people in emergency need with available **Blood Donors, Oxygen Suppliers, Ambulances, and Volunteers** using OOP, Collections, Custom Exceptions, Multithreading, Generics, Stream API, File Persistence, and JDBC.

---

## 1. Architecture & Data Flow

```text
Main -> Application (Menu & InputHandler)
          |--> UserManager / AdminVerification -> UserDatabase (ArrayList)
          |--> ResourceManager / ResourceValidator -> ResourceDatabase (ArrayList) + ResourceIdStore (HashSet)
          |--> RequestManager -> RequestDatabase (LinkedList FIFO) + RequestStatusStore (HashMap)
          |--> RequestProcessor -> MatchingTask (Runnable) -> ResourceMatcher (BloodMatcher / OxygenMatcher)
          |                    \-> NotificationThread (Thread) + RequestHistory (ArrayList)
          \--> FilePersistence (CSV in data/) & JdbcManager (SQL CRUD)
```

---

## 2. Major Modules

| Package | Key Classes | Purpose |
|---|---|---|
| `com.emergency.user` | `User`, `EmergencyContact`, `UserProfile`, `UserRegistration`, `UserLogin`, `UserValidator`, `AdminVerification`, `UserManager` | User registration, login, validation, profile display, provider verification |
| `com.emergency.resource` | `Resource`, `BloodDonor`, `OxygenSupplier`, `Ambulance`, `Volunteer`, `ResourceValidator`, `ResourceManager` | Resource hierarchy (inheritance & polymorphism) and validation |
| `com.emergency.request` | `EmergencyRequest`, `BloodRequest`, `OxygenRequest`, `AmbulanceRequest`, `VolunteerRequest`, `RequestManager`, `RequestHistory` | Request creation, FIFO queue insertion, completed history |
| `com.emergency.database` | `UserDatabase`, `ResourceDatabase`, `RequestDatabase`, `ResourceIdStore`, `RequestStatusStore`, `GenericRepository`, `FilePersistence`, `JdbcManager` | Collections storage, Generics (`<T>`), Stream filtering, CSV file persistence, JDBC CRUD |
| `com.emergency.matching` | `ResourceMatcher`, `BloodMatcher`, `OxygenMatcher`, `EmergencyAssignment` | City-first & compatibility-based resource matching |
| `com.emergency.threads` | `RequestProcessor`, `MatchingTask`, `NotificationThread`, `RequestBuffer` | Multithreading (`Thread`, `Runnable`) and producer-consumer (`wait()`/`notifyAll()`) |
| `com.emergency.exceptions` | `DuplicateUserException`, `DuplicateResourceException`, `InvalidRequestException`, `InvalidResourceException`, `ResourceNotFoundException` | Custom checked exceptions for error handling |
| `com.emergency.test` | `ProjectTest` | Automated unit & integration tests |

---

## 3. Setup & Execution Guidance

### Prerequisites
- Java JDK 17+ (`javac` and `java`)

### Compile All Files
```bash
cd "EmergencyResourceMatcher 2"
mkdir -p out
javac -d out -sourcepath src $(find src -name "*.java")
```

### Run the Terminal Application
```bash
java -cp out com.emergency.main.Main
```

### Run Automated Tests (Test Evidence)
```bash
java -ea -cp out com.emergency.test.ProjectTest
```
Expected output: `ALL PROJECT TESTS PASSED SUCCESSFULLY!`

---

## 4. Limitations & Notes
- **In-memory + CSV Persistence:** By default, the app stores active state in Java Collections and persists users/resources to `data/*.csv` using `FilePersistence`.
- **JDBC Support:** `JdbcManager.java` provides full `PreparedStatement`/`ResultSet` CRUD logic; to connect it to a live SQL database (MySQL/SQLite), include the corresponding JDBC driver `.jar` on the classpath.
- **Simulated Notifications:** `NotificationThread` simulates SMS alerts in the console.

---

## 5. Team Members (4 Members)

| Member | Assigned Modules |
|---|---|
| **Member 1 (Shubhleen)** | `com.emergency.user.*`, `UserDatabase.java`, `README.md` |
| **Member 2 (Surbhi)** | `com.emergency.resource.*`, `com.emergency.exceptions.*`, `FilePersistence.java`, `JdbcManager.java` |
| **Member 3 (Harjas)** | `com.emergency.matching.*`, `ResourceDatabase.java` (Streams), `RequestDatabase.java`, `RequestStatusStore.java`, `ResourceIdStore.java`, `GenericRepository.java` |
| **Member 4 (Muskan)** | `com.emergency.request.*`, `com.emergency.threads.*`, `com.emergency.main.*`, `ProjectTest.java` |
