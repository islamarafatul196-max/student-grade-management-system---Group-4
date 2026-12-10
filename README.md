# Student Grade Management System

CS155 Final Project, Fall 2026, Group 4

## GitHub Repository

https://github.com/islamarafatul196-max/student-grade-management-system---Group-4

## Group Members

- Mohammad Arfatul Islam Tanha
- Abdulaziz M Y A Gholoum
- Anna Ernst
- Bryce Wheetley
- Kourtney Stewart

## Description

A menu-driven Java console program that stores student names and grades
using two parallel one-dimensional arrays (`studentNames` and
`studentGrades`). It supports up to 50 students with grades from 0 to 100.

Menu options:

1. Add Student and Grade
2. Display All Students and Grades
3. Find a Student's Grade
4. Calculate Class Average
5. Find Highest and Lowest Grades
6. Exit

All input is validated: letters or out-of-range numbers at the menu, blank
names, duplicate names, and grades outside 0 to 100 show a friendly message
instead of crashing the program. No `ArrayList`, `HashMap`, or database is used.

## Files

| File | Purpose |
|------|---------|
| `StudentGradeManagementSystem.java` | Program source code |
| `README.md` | This file |
| `report.docx` | Project report |
| `screenshots/` | Screenshots of sample runs |

## How to Compile and Run

### Command line

Requires Java (JDK 8 or newer).

```
javac StudentGradeManagementSystem.java
java StudentGradeManagementSystem
```

### NetBeans

1. File > New Project > Java with Ant (or Java with Maven) > Java Application.
2. Name the project `StudentGradeManagementSystem` and finish.
3. Open the generated main class and replace its contents with
   `StudentGradeManagementSystem.java`. If NetBeans added a `package ...;`
   line at the top of its file, keep that line above the code.
4. Right-click the file and choose **Run File** (Shift+F6).
5. Type your input in the Output window at the bottom.

## Sample Run

```
Welcome to Student Grade Management System
1. Add Student and Grade
2. Display All Students and Grades
3. Find a Student's Grade
4. Calculate Class Average
5. Find Highest and Lowest Grades
6. Exit
Enter your choice: 1
Enter student name: Alice
Enter student grade: 85
Student added successfully.
...
Enter your choice: 2
List of Students and Grades:
Alice - 85
Bob - 92
```
