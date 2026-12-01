# Library Hub – Library Management System

A console-based Library Management System developed using Java. The application manages books, students, and librarians while handling book issuing, returning, availability, and due-date tracking.

## Features

### 1. Book Management
- Add new books.
- View all available book records.
- Search books using Book ID.
- Update book details.
- Remove books.

### 2. Student Management
- Register students.
- View student records.
- Search students using Student ID.
- Update student details.
- Remove students.

### 3. Librarian Management
- Add librarians.
- View librarian records.
- Search librarians using Librarian ID.
- Update librarian details.
- Remove librarians.

### 4. Book Circulation
- Issue books to registered students.
- Return issued books.
- Track issue dates and due dates.
- Automatically set a 14-day borrowing period.
- Limit each student to a maximum of 3 active book loans.

### 5. Availability and Tracking
- Track total and available copies of books.
- View currently available books.
- View issued books.
- Identify overdue books.

## Technologies Used

- **Language:** Java
- **Collections:** ArrayList and HashMap
- **Date Handling:** Java LocalDate
- **Interface:** Console-based

## OOP Concepts Used

- **Encapsulation:** Private attributes with getters and setters.
- **Inheritance:** Student and Librarian inherit from the Person class.
- **Classes and Objects:** Separate classes represent books, people, and loan records.
- **Exception Handling:** Exceptions are used to prevent invalid operations.

## Project Structure

```text
java_project/
│
└── src/
    ├── model/
    │   ├── Book.java
    │   ├── Person.java
    │   ├── Student.java
    │   ├── Librarian.java
    │   └── Loan.java
    │
    ├── service/
    │   └── LibraryService.java
    │
    └── Main.java
```

## How to Run

### Prerequisites
- Java JDK 11 or later
- VS Code or any Java-supported IDE

### Using Terminal

1. Open the project folder in the terminal.
2. Compile the Java files:

```bash
javac -d out src/model/*.java src/service/*.java src/Main.java
```

3. Run the application:

```bash
java -cp out Main
```

## Data Storage

The application uses `HashMap` and `ArrayList` to store records during execution. Data is maintained in memory and is reset when the application is closed.

## Author

**shweeps57**

---

*Library Hub – A simple Java-based Library Management System.*
