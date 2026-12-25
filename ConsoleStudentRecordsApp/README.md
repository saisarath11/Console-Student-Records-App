# Console Student Records App

A beginner-friendly, menu-driven **Core Java** console application for managing student records, built for the **Edvyro Java Development Internship**.

The application stores student records in memory using an `ArrayList`, safely reads user input with `Scanner`, enforces data validation rules, supports optional sorting with `Comparator`, and computes class statistics—all without external libraries or databases.

---

## Features

- **Add Student**: Creates a new student record with unique positive ID, name, course, academic year (`1–6`), and marks (`0–100`).
- **List All Students**: Displays all records in a formatted table with optional display orders:
  - Default (order added)
  - Sorted by Name (A–Z) using `Comparator`
  - Sorted by Marks (High to Low) using `Comparator`
  - Sorted by Marks (Low to High) using `Comparator`
- **Search Student by ID**: Quickly locates and displays a student record by ID.
- **Update Student**: Updates an existing student's name, course, year, and/or marks (press `Enter` on any prompt to keep the current value).
- **Delete Student**: Removes a student record with a `y/n` confirmation prompt to prevent accidental deletion.
- **Display Class Summary**: Shows total student count, class average marks, and the top three students ranked by marks.
- **Robust Input Validation**:
  - Enforces unique positive student IDs.
  - Validates marks within `0` to `100` and year within `1` to `6`.
  - Rejects empty names or courses.
  - Gracefully handles invalid input types (e.g., letters where numbers are expected) without crashing.

---

## Project Structure

```text
ConsoleStudentRecordsApp/
├── src/
│   ├── Student.java          # Model class representing a student record
│   ├── StudentManager.java   # Manages ArrayList storage, CRUD, sorting, and summaries
│   ├── InputHelper.java      # Safe Scanner input reading and validation helpers
│   └── Main.java             # Application entry point and menu loop
└── README.md                 # Project documentation
```

---

## Requirements

- **Java Development Kit (JDK)** 8 or higher (tested with **OpenJDK 25.0.3**)
- No external libraries, frameworks, or database required

---

## How to Compile and Run

1. Open a terminal and navigate to the project directory:
   ```bash
   cd ConsoleStudentRecordsApp
   ```

2. Compile the Java source files into an `out` directory:
   ```bash
   javac -d out src/Student.java src/InputHelper.java src/StudentManager.java src/Main.java
   ```
   *(On Windows PowerShell, you can also use `src\*.java` instead of listing each file.)*

3. Run the application:
   ```bash
   java -cp out Main
   ```

---

## Sample Console Output

```text
==========================================
   Welcome to Console Student Records App
==========================================
--------------- MAIN MENU ----------------
1. Add Student
2. List All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Display Class Summary
7. Exit
------------------------------------------
Enter your choice (1-7): abc
  [Error] Invalid input. Please enter a whole number.
Enter your choice (1-7): 1

--- Add New Student ---
Enter Student ID: -5
  [Error] Please enter a positive whole number greater than 0.
Enter Student ID: 101
Enter Name: Aarav Sharma
Enter Course: B.Tech CS
Enter Year (1-6): 2
Enter Marks (0-100): 120
  [Error] Please enter a value between 0 and 100.
Enter Marks (0-100): 91.5

  [Success] Student added successfully!
  Student ID: 101 | Name: Aarav Sharma | Course: B.Tech CS | Year: 2 | Marks: 91.50

--------------- MAIN MENU ----------------
1. Add Student
2. List All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Display Class Summary
7. Exit
------------------------------------------
Enter your choice (1-7): 2

--- List All Students ---
Choose display order:
  1. Default (Order Added)
  2. Sort by Name (A-Z)
  3. Sort by Marks (High to Low)
  4. Sort by Marks (Low to High)
Select option (1-4): 2

Showing 4 student(s) [Sorted by Name (A-Z)]:
---------------------------------------------------------------------
ID       | Name                 | Course             | Year |  Marks
---------------------------------------------------------------------
101      | Aarav Sharma         | B.Tech CS          | 2    |  91.50
104      | Ananya Patel         | B.Sc CS            | 4    |  88.00
102      | Priya Nair           | B.Tech IT          | 3    |  95.00
103      | Rohan Verma          | BCA                | 1    |  78.25
---------------------------------------------------------------------

--------------- MAIN MENU ----------------
1. Add Student
2. List All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Display Class Summary
7. Exit
------------------------------------------
Enter your choice (1-7): 6

--- Class Summary ---
Total Students : 4
Class Average  : 88.19

Top 3 Student(s) by Marks:
------------------------------------------------------------------
  #1 | ID: 102    | Priya Nair           | B.Tech IT       | 95.00
  #2 | ID: 101    | Aarav Sharma         | B.Tech CS       | 91.50
  #3 | ID: 104    | Ananya Patel         | B.Sc CS         | 88.00
------------------------------------------------------------------

--------------- MAIN MENU ----------------
1. Add Student
2. List All Students
3. Search Student by ID
4. Update Student
5. Delete Student
6. Display Class Summary
7. Exit
------------------------------------------
Enter your choice (1-7): 7

Thank you for using Console Student Records App. Goodbye!
```

---

## Core Concepts Demonstrated

- **Object-Oriented Programming (OOP)**: Encapsulation with private fields, constructors, getters/setters, and clear separation of responsibilities across classes.
- **Collections Framework**: Storing and manipulating dynamic records with `ArrayList`.
- **Sorting with `Comparator`**: Reusable comparators for sorting by name and marks without mutating the original list order.
- **Exception Handling & Input Validation**: Safe parsing via `Scanner.nextLine()` and `try/catch` blocks for `NumberFormatException`.
- **Clean Console UX**: Formatted tabular output, confirmation prompts, and informative status messages.

---

## Author

Built by Sarath G as part of the **Edvyro Java Development Internship**.
