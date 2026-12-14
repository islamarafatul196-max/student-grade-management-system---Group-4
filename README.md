# Student Grade Management System

CS155 Final Project, Fall 2026, Group 4

## GitHub Repository

https://github.com/kourtneystewart/student-grade-management-system---Group-4

## Participating Group Members

- Mohammad Arfatul Islam Tanha
- Abdulaziz M Y A Gholoum
- Bryce Wheetley
- Kourtney Stewart

## Description

A menu-driven Java console program that stores student names and
grades using two parallel one-dimensional arrays (studentNames
and studentGrades).

The program supports up to 50 students with grades ranging
from 0 to 100, including decimal grades rounded to two
decimal places.

## Menu Options

1. Add Student and Grade
2. Display All Students and Grades
3. Find a Student's Grade
4. Calculate Class Average
5. Find Highest and Lowest Grades
6. Exit

## Program Features

- Stores student names and grades using parallel 1D arrays.
- Supports whole-number and decimal grades.
- Displays all student records and the total student count.
- Searches for students regardless of capitalization.
- Validates blank names and handles unsuccessful searches.
- Prevents duplicate student records.
- Calculates the class average.
- Identifies the highest and lowest grades.
- Handles invalid menu selections and grades.
- Enforces the maximum limit of 50 students.
- Handles closed input without crashing.

No ArrayList, HashMap, or database is used.

## Files

| File | Purpose |
| --- | --- |
| StudentGradeManagementSystem.java | Final Java source code |
| README.md | Project information and instructions |
| report.docx | Final project report |
| screenshots/ | Screenshots of program testing |
| .gitignore | Excludes unnecessary files |

## How to Compile and Run

Requires Java (JDK 8 or newer).

### Command Line

```bash
javac StudentGradeManagementSystem.java
java StudentGradeManagementSystem
```

### Eclipse

1. Open Eclipse and create a new Java project.
2. Name the project StudentGradeManagementSystem.
3. Create a Java class named StudentGradeManagementSystem.
4. Copy the Java source code into the class.
5. Save the file.
6. Select Run As > Java Application.
7. Enter your selections in the Console.

### NetBeans

1. Create a new Java Application project.
2. Name the project StudentGradeManagementSystem.
3. Add the Java source code to the main class.
4. Right-click the file and select Run File.
5. Enter your selections in the Output window.

## Sample Run

```text
Welcome to Student Grade Management System

1. Add Student and Grade
2. Display All Students and Grades
3. Find a Student's Grade
4. Calculate Class Average
5. Find Highest and Lowest Grades
6. Exit

Enter your choice: 1
Enter student name: Alice
Enter student grade: 85.25
Student added successfully.

Enter your choice: 1
Enter student name: Bob
Enter student grade: 92
Student added successfully.

Enter your choice: 2
List of Students and Grades:
------------------------------
Alice - 85.25
Bob - 92.0
------------------------------
Total Students: 2

Enter your choice: 3
Enter student name: BOB
Bob's Grade: 92.0

Enter your choice: 4
Class Average: 88.63

Enter your choice: 5
Highest Grade: Bob - 92.0
Lowest Grade: Alice - 85.25

Enter your choice: 6
Exiting the program. Goodbye!
```

## Group Contributions

All participating members contributed through programming,
documentation, testing, or project integration.

Individual contributions are documented in the final project
report, with repository changes recorded in the GitHub
commit history.
