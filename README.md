# MediTrack

A simple command-line application built in Java to manage a small clinic or hospital. You can add doctors, register patients, book appointments, cancel them, and generate bills — all from your terminal. No database, no UI framework — just pure Java running in the console.

---

## Table of Contents

- [What Does This App Do?](#what-does-this-app-do)
- [How to Run](#how-to-run)
- [Step-by-Step Usage Guide](#step-by-step-usage-guide)
- [Doctor Specializations Available](#doctor-specializations-available)
- [Appointment Lifecycle](#appointment-lifecycle)
- [How Billing Works](#how-billing-works)
- [How the Code Is Organized](#how-the-code-is-organized)
- [Detailed Class Breakdown](#detailed-class-breakdown)
- [Design Patterns Used](#design-patterns-used)
- [OOP Concepts Used](#oop-concepts-used)
- [Class Hierarchy Diagram](#class-hierarchy-diagram)
- [Important Notes & Limitations](#important-notes--limitations)
- [Built With](#built-with)

---

## What Does This App Do?

MediTrack is a **hospital/clinic management system** that runs in your terminal. When you start the app, you see a menu with numbered options. You type a number, press Enter, and it takes you through that action step by step.

Here's everything you can do:

| # | Action | What It Does |
|---|--------|-------------|
| 1 | Add Doctor | Register a new doctor with their name, age, specialization, and consultation fee. The system gives them a unique ID automatically. |
| 2 | View Doctors | Prints a list of all doctors currently in the system. Shows their name and specialization. |
| 3 | Add Patient | Register a new patient with their name and age. They also get a unique auto-generated ID. |
| 4 | View Patients | Prints a list of all patients currently in the system. |
| 5 | Create Appointment | Link a doctor and a patient together by entering their IDs. The appointment starts with a "PENDING" status. |
| 6 | View Appointments | Shows all appointments — who the doctor is, who the patient is, and the current status (Pending/Cancelled). |
| 7 | Cancel Appointment | Cancel an appointment by typing its ID. When cancelled, the system sends a console notification automatically (via the Observer pattern). |
| 8 | Generate Bill | Enter a consultation amount and choose the bill type (Regular or Insurance). The system calculates and shows the final amount with charges applied. |
| 9 | Search Doctor | Type part of a doctor's name and the system shows all matching doctors. Case-insensitive — "kar" will match "Dr. Kartikeya". |
| 10 | Search Patient | Same as doctor search, but for patients. |
| 0 | Exit | Closes the application. All data is lost since everything is stored in memory. |

---

## How to Run

### Prerequisites

- **Java 17 or higher** must be installed on your machine.
- Verify by running:

```bash
java --version
```

### Steps

1. Open a terminal and navigate to the project root folder (`MediTrack/`).

2. Compile all the Java files:

```bash
javac -d out src/com/airtribe/meditrack/**/*.java src/com/airtribe/meditrack/Main.java
```

This compiles everything and puts the `.class` files inside the `out/` folder.

3. Run the application:

```bash
java -cp out com.airtribe.meditrack.Main
```

4. You'll see the main menu. Type a number and press Enter to get started.

### If You're Using IntelliJ IDEA

Just open the project folder, right-click on `Main.java`, and select **Run 'Main'**. IntelliJ will handle the compilation for you.

---

## Step-by-Step Usage Guide

### Adding a Doctor

```
===== MEDITRACK MENU =====
Enter choice: 1
Enter doctor name: Dr. Sharma
Enter age: 45
Select specialization:
0. CARDIOLOGY
1. DERMATOLOGY
2. ORTHOPEDICS
3. NEUROLOGY
4. GENERAL
2
Enter consultation fee: 500
Doctor added successfully.
```

The doctor gets an auto-generated ID (e.g., 1001). You'll need this ID later to create appointments.

### Adding a Patient

```
Enter choice: 3
Enter patient name: Rahul Kumar
Enter age: 30
Patient added successfully.
```

The patient also gets an auto-generated ID (e.g., 1002).

### Viewing Doctors / Patients

```
Enter choice: 2
Doctor[Dr. Sharma, ORTHOPEDICS]
```

```
Enter choice: 4
Patient[Rahul Kumar]
```

### Creating an Appointment

```
Enter choice: 5
Enter doctor ID: 1001
Enter patient ID: 1002
Appointment created. Status: PENDING
```

The appointment gets its own ID (e.g., 1003). It starts as PENDING.

### Cancelling an Appointment

```
Enter choice: 7
Enter appointment ID to cancel: 1003
Notification: Appointment 1003 status changed to CANCELLED
Appointment cancelled.
```

Notice the "Notification" line — that's the Observer pattern in action. The `ConsoleNotificationObserver` automatically prints a message whenever an appointment status changes.

### Generating a Bill

```
Enter choice: 8
Enter consultation amount: 1000
Select Bill Type: REGULAR / INSURANCE
REGULAR
Total Bill: 1180.0
Total bill (with tax): 1180.0
```

### Searching

```
Enter choice: 9
Enter keyword to search doctor: shar
Doctor[Dr. Sharma, ORTHOPEDICS]
```

The search is case-insensitive — typing "shar", "Shar", or "SHAR" all work the same way.

---

## Doctor Specializations Available

These are the fixed specializations a doctor can be assigned. You pick one from the list when adding a new doctor.

| # | Specialization | Description |
|---|----------------|-------------|
| 0 | CARDIOLOGY | Heart-related treatments |
| 1 | DERMATOLOGY | Skin-related treatments |
| 2 | ORTHOPEDICS | Bone and joint treatments |
| 3 | NEUROLOGY | Brain and nerve-related treatments |
| 4 | GENERAL | General medicine / family doctor |

---

## Appointment Lifecycle

Every appointment goes through a simple lifecycle:

```
Created → PENDING → (user cancels) → CANCELLED
```

- When you create an appointment, it starts as **PENDING**.
- You can cancel it, which changes the status to **CANCELLED**.
- The `CONFIRMED` status exists in the enum but isn't used in the current version of the app — it's there for future use.
- There is **no way to confirm** an appointment in the current menu. That could be added later.

---

## How Billing Works

Billing is independent of appointments in the current version. You just enter an amount and a bill type, and the system calculates the total.

### Two Types of Bills

| Bill Type | What Happens | Formula | Example (₹1000) |
|-----------|-------------|---------|-----------------|
| **Regular** | Adds 18% GST/tax | `amount + (amount × 0.18)` | ₹1000 + ₹180 = **₹1180** |
| **Insurance** | Adds 80% surcharge | `amount + (amount × 0.80)` | ₹1000 + ₹800 = **₹1800** |

### How It Works Internally

- The `BillFactory` class takes the user's input ("REGULAR" or "INSURANCE") and creates the correct bill object.
- `RegularBill` uses the tax rate from `Constants.java` (currently set to `0.18`).
- `InsuranceBill` has its own hardcoded rate of `0.80`.
- Both extend the abstract `Bill` class and override the `generateBill()` method — this is **polymorphism** in action.

---

## How the Code Is Organized

```
src/com/airtribe/meditrack/
│
├── Main.java                  # The starting point — runs the menu and handles user input
│
├── entity/                    # The main data classes (things the app works with)
│   ├── MedicalEntity.java     # A base class that says "every entity should have a summary"
│   ├── Person.java            # A base class for people (has id, name, age)
│   ├── Doctor.java            # A doctor — extends Person, has specialization and fee
│   ├── Patient.java           # A patient — extends Person
│   ├── Appointment.java       # An appointment linking a doctor and a patient
│   ├── Bill.java              # Base class for bills
│   ├── RegularBill.java       # A regular bill with 18% tax
│   ├── InsuranceBill.java     # An insurance bill with 80% surcharge
│   └── BillSummary.java       # A record of a bill with id, amount, and date
│
├── enums/                     # Fixed sets of values
│   ├── Specialization.java    # Doctor specializations (Cardiology, Neurology, etc.)
│   └── AppointmentStatus.java # Appointment states: PENDING, CONFIRMED, CANCELLED
│
├── service/                   # The business logic layer
│   ├── DoctorService.java     # Add, update, remove, and search doctors
│   ├── PatientService.java    # Add, update, remove, and search patients
│   └── AppointmentService.java# Create, cancel, and look up appointments
│
├── interfaces/                # Contracts that classes agree to follow
│   ├── Searchable.java        # Any service that supports keyword search
│   ├── Payable.java           # Anything that can be paid (bills)
│   └── AppointmentObserver.java # Gets notified when appointment status changes
│
├── factory/
│   └── BillFactory.java       # Creates the right type of bill based on user input
│
├── observer/
│   └── ConsoleNotificationObserver.java  # Prints a message when an appointment is cancelled
│
├── exception/                 # Custom error types
│   ├── AppointmentNotFoundException.java # Thrown when an appointment ID doesn't exist
│   └── InvalidDataException.java         # Thrown when input data is invalid
│
├── util/                      # Helper/utility classes
│   ├── DataStore.java         # A simple in-memory storage (like a mini database using HashMap)
│   ├── IdGenerator.java       # Generates unique IDs (starts from 1001, goes up)
│   ├── Validator.java         # Checks if name or age values are valid
│   ├── DateUtil.java          # Placeholder for date-related helpers (empty)
│   └── CSVUtil.java           # Placeholder for CSV import/export (empty)
│
├── constants/
│   └── Constants.java         # Stores fixed values like the tax rate (18%)
│
└── test/
    └── TestRunner.java        # Placeholder for running tests (empty)
```

---

## Detailed Class Breakdown

### Entity Layer (the data classes)

#### `MedicalEntity` (Abstract)
The topmost parent class. It only has one rule: any class extending it **must** provide a `getSummary()` method. This is how the app knows how to print a one-line description of any entity.

#### `Person` (Abstract, extends MedicalEntity)
Represents any human in the system. Holds three things:
- `id` — a unique number assigned automatically
- `name` — the person's name
- `age` — the person's age

Both `Doctor` and `Patient` extend this class so they don't have to repeat these fields.

#### `Doctor` (extends Person)
Adds two extra fields on top of what `Person` already has:
- `specialization` — what kind of doctor they are (Cardiology, Dermatology, etc.)
- `consultationCharges` — how much they charge per visit

When you call `getSummary()`, it returns something like: `Doctor[Dr. Sharma, ORTHOPEDICS]`

#### `Patient` (extends Person)
A simple class — just a person with no extra fields. It implements `Cloneable`, which means you can create a copy of a patient object if needed.

When you call `getSummary()`, it returns something like: `Patient[Rahul Kumar]`

#### `Appointment`
Links a doctor and a patient together. Has:
- `id` — unique appointment ID
- `doctor` — the Doctor object
- `patient` — the Patient object
- `status` — starts as `PENDING`, can be changed to `CANCELLED`

Also implements `Cloneable` for safe copying.

#### `Bill` (Abstract)
The base class for all bills. Holds the `amount` and defines:
- `generateBill()` — abstract method that child classes must implement to calculate the total
- `pay()` — from the `Payable` interface, just calls `generateBill()`

#### `RegularBill` (extends Bill)
Calculates the total as: `amount + (amount × 0.18)`. The 0.18 (18%) comes from `Constants.TAX_RATE`.

#### `InsuranceBill` (extends Bill)
Calculates the total as: `amount + (amount × 0.80)`. The 80% is hardcoded inside the class.

#### `BillSummary`
A simple record-like class that stores a bill's ID, total amount, and date. It's defined but not actively used in the current menu flow — likely kept for future features.

---

### Service Layer (the business logic)

#### `DoctorService`
Manages all doctor-related operations:
- `addDoctor(doctor)` — stores a doctor in the data store
- `updateDoctor(doctor)` — replaces an existing doctor (same ID)
- `removeDoctor(id)` — removes a doctor by ID
- `search(keyword)` — finds doctors whose name contains the keyword (case-insensitive)

Implements the `Searchable<Doctor>` interface.

#### `PatientService`
Exactly the same structure as `DoctorService`, but for patients. Implements `Searchable<Patient>`.

#### `AppointmentService`
Handles appointments and also manages the **Observer pattern**:
- `create(appointment)` — stores a new appointment
- `cancel(id)` — finds the appointment, cancels it, and **notifies all observers**
- `getAppointment(id)` — retrieves an appointment by ID
- `addObserver(observer)` — registers an observer that will be notified on cancellation

If you try to cancel an appointment that doesn't exist, it throws `AppointmentNotFoundException`.

---

### Interfaces (the contracts)

#### `Searchable<T>`
Any service that implements this must provide a `search(String keyword)` method that returns a list of matching results. It also has a default method `supportsSearch()` that returns `true`.

Both `DoctorService` and `PatientService` implement this.

#### `Payable`
Any class that implements this must provide a `pay()` method. The `Bill` class implements it. There's also a default method `isPaid()` that returns `false` (can be overridden later).

#### `AppointmentObserver`
Any class that implements this must provide a `notify(Appointment)` method. When an appointment is cancelled, the `AppointmentService` calls `notify()` on every registered observer.

Currently, only `ConsoleNotificationObserver` implements this — it just prints a message to the console.

---

### Utility Classes (helpers)

#### `DataStore<T>`
A generic in-memory storage backed by a `HashMap<Integer, T>`. Think of it as a mini database table:
- `add(id, obj)` — store an object with an integer key
- `get(id)` — retrieve an object by its key
- `getAll()` — get all stored objects
- `remove(id)` — delete an object by its key

Each service (`DoctorService`, `PatientService`, `AppointmentService`) has its own `DataStore` instance.

#### `IdGenerator` (Singleton)
Generates unique IDs for doctors, patients, and appointments. It uses `AtomicInteger` starting at 1000, so the first ID generated is **1001**, then 1002, 1003, and so on.

It's a **Singleton** — there's only one instance in the entire app, accessed via `IdGenerator.getInstance()`. This makes sure no two entities ever get the same ID, even if multiple parts of the code request IDs at the same time (thread-safe thanks to `AtomicInteger` and `synchronized`).

#### `Validator`
Provides two static validation methods:
- `nameValidation(name)` — throws `InvalidDataException` if the name is null or empty
- `ageValidation(age)` — throws `InvalidDataException` if the age is 0 or negative

Note: These validators are defined but **not currently called** from `Main.java`. They're ready to be used when input validation is wired up.

#### `CSVUtil` and `DateUtil`
Both are empty placeholder classes — no logic inside. They're there as a skeleton for future features like exporting data to CSV files or formatting dates.

---

### Factory

#### `BillFactory`
A static factory that takes a string (`"REGULAR"` or `"INSURANCE"`) and an amount, and returns the correct `Bill` subclass:
- `"INSURANCE"` → creates an `InsuranceBill`
- `"BILL"` → creates a `RegularBill`
- Anything else → throws `IllegalArgumentException`

Note: To create a regular bill from the menu, you currently need to type `"BILL"` (not `"REGULAR"`), because the factory checks for the string `"BILL"`.

---

### Observer

#### `ConsoleNotificationObserver`
Implements `AppointmentObserver`. When an appointment is cancelled, it prints:
```
Notification: Appointment 1003 status changed to CANCELLED
```

This class is registered as an observer in `Main.java` when the app starts:
```java
appointmentService.addObserver(new ConsoleNotificationObserver());
```

You could add more observers (e.g., one that sends an email, one that logs to a file) without changing any existing code — that's the beauty of the Observer pattern.

---

### Exceptions (custom errors)

#### `AppointmentNotFoundException`
Thrown when you try to cancel an appointment with an ID that doesn't exist. Extends `RuntimeException`, so it doesn't need to be explicitly caught (unchecked exception).

#### `InvalidDataException`
Thrown by the `Validator` class when invalid data is provided (empty name, negative age). Also extends `RuntimeException`.

---

## Design Patterns Used

### 1. Singleton Pattern — `IdGenerator`

**Problem:** We need one centralized counter to generate unique IDs. If multiple parts of the app created their own counters, we'd get duplicate IDs.

**Solution:** `IdGenerator` has a private constructor — you can't do `new IdGenerator()`. Instead, you call `IdGenerator.getInstance()`, which always returns the same single instance. The counter is thread-safe thanks to `AtomicInteger`.

### 2. Factory Pattern — `BillFactory`

**Problem:** The user types a string like "REGULAR" or "INSURANCE". We need to create the right type of bill object without writing `if-else` logic everywhere.

**Solution:** `BillFactory.createBill(type, amount)` takes the string and returns the right `Bill` subclass. The rest of the code doesn't need to know which specific bill class was created — it just works with the `Bill` type.

### 3. Observer Pattern — `AppointmentObserver`

**Problem:** When an appointment is cancelled, we want to notify the user (and potentially other systems in the future). But we don't want `AppointmentService` to be tightly coupled to the notification logic.

**Solution:** `AppointmentService` maintains a list of observers. When a cancellation happens, it loops through all observers and calls `notify()` on each one. Right now there's only `ConsoleNotificationObserver`, but you could add more without changing `AppointmentService` at all.

---

## OOP Concepts Used

### Inheritance
```
MedicalEntity (abstract)
  └── Person (abstract)
        ├── Doctor
        └── Patient

Bill (abstract)
  ├── RegularBill
  └── InsuranceBill
```
Child classes reuse fields and methods from parent classes. `Doctor` doesn't need to define `id`, `name`, or `age` — it gets them from `Person`.

### Abstraction
`MedicalEntity`, `Person`, and `Bill` are **abstract classes** — you can't create objects from them directly. They exist to define a common structure that child classes must follow. For example, every `MedicalEntity` must have a `getSummary()` method.

### Interfaces
`Payable`, `Searchable`, and `AppointmentObserver` are **interfaces** — they define what methods a class must have, but not how they work. This allows different classes to implement the same interface in different ways.

### Encapsulation
All fields (like `name`, `age`, `amount`) are **private**. The outside world can only read them through getter methods like `getName()` or `getAge()`. This protects the data from being changed unexpectedly.

### Polymorphism
The `generateBill()` method behaves differently depending on whether it's called on a `RegularBill` or an `InsuranceBill`. But the code in `Main.java` doesn't care which one it is — it just calls `bill.generateBill()` and gets the right answer. That's polymorphism.

### Generics
`DataStore<T>` can store any type — `DataStore<Doctor>`, `DataStore<Patient>`, `DataStore<Appointment>`. Same code, different types. No need to write separate storage classes for each entity. Similarly, `Searchable<T>` works with any entity type.

### Enums
`Specialization` and `AppointmentStatus` are **enums** — they define a fixed set of allowed values. You can't accidentally set a doctor's specialization to "MAGIC" or an appointment's status to "MAYBE". The compiler enforces it.

### Cloneable
`Patient` and `Appointment` implement `Cloneable`, which means you can create independent copies of these objects using the `clone()` method. This is useful when you want to pass data around without risking accidental modifications to the original object.

---

## Class Hierarchy Diagram

```
                    MedicalEntity (abstract)
                    ├── getSummary() [abstract]
                    │
                    └── Person (abstract)
                        ├── id, name, age
                        ├── getId(), getName(), getAge()
                        │
                        ├── Doctor
                        │   ├── specialization, consultationCharges
                        │   ├── getSpecialization(), getConsultationCharges()
                        │   └── getSummary() → "Doctor[name, specialization]"
                        │
                        └── Patient (Cloneable)
                            ├── clone()
                            └── getSummary() → "Patient[name]"


                    Bill (abstract, implements Payable)
                    ├── amount
                    ├── generateBill() [abstract]
                    ├── pay() → calls generateBill()
                    │
                    ├── RegularBill
                    │   └── generateBill() → amount + (amount × 0.18)
                    │
                    └── InsuranceBill
                        └── generateBill() → amount + (amount × 0.80)


                    Appointment (Cloneable)
                    ├── id, doctor, patient, status
                    ├── cancel() → sets status to CANCELLED
                    └── clone()


Interfaces:
    Searchable<T>         → search(keyword): List<T>
    Payable               → pay(): double
    AppointmentObserver   → notify(Appointment)
```

---

## Important Notes & Limitations

| Note | Detail |
|------|--------|
| **In-memory only** | All data lives in `HashMap` objects. When you close the app, everything is gone. There's no file or database saving. |
| **Auto-generated IDs** | IDs start from 1001 and go up by 1. You can't set custom IDs. |
| **No input validation in menu** | The `Validator` class exists but isn't wired into `Main.java` yet. Entering bad data (like a negative age) won't be caught. |
| **Bill type mismatch** | In the menu, it says "REGULAR / INSURANCE", but `BillFactory` actually checks for "BILL" (not "REGULAR") for regular bills. |
| **No appointment confirmation** | The `CONFIRMED` status exists in the enum but there's no menu option to confirm an appointment. |
| **Empty utility classes** | `CSVUtil`, `DateUtil`, and `TestRunner` are empty — they're scaffolding for future features. |
| **No date/time on appointments** | Appointments don't store when they were created. A date field could be added later. |
| **Single-user** | The app is designed for one user at a time in a single terminal session. |

---

## Future Improvements (ideas)

- Wire up `Validator` to validate user input in the menu
- Add a "Confirm Appointment" option
- Store appointment date and time
- Save/load data to CSV files using `CSVUtil`
- Add unit tests in `TestRunner`
- Fix `BillFactory` to accept "REGULAR" instead of "BILL"
- Add a database or file-based persistence so data survives restarts

---

## Built With

- **Language:** Java (17+)
- **Build Tool:** IntelliJ IDEA project (`.iml` file present)
- **External Libraries:** None — everything is built using core Java only
