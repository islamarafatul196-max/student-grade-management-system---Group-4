/*
 * =====================================================================
 *  Project : Student Grade Management System
 *  Course  : CS155 - Fall 2026 - Final Project
 *  Authors : Mohammad Arfatul Islam Tanha, Bryce Wheetley,
 *            Kourtney Stewart, Anna Ernst, Abdulaziz M Y A Gholoum
 *            (Group 4)
 *
 *  Description:
 *    A menu-driven console program that stores student names and
 *    grades in two PARALLEL one-dimensional arrays. The user can add
 *    students, display all records, search for a student's grade,
 *    calculate the class average, and find the highest and lowest
 *    grades.
 *
 *  Parallel arrays:
 *    studentNames[i]  holds the name of student number i
 *    studentGrades[i] holds the grade of that SAME student
 *    The same index i always refers to the same student.
 *
 *  Constraints followed:
 *    - Maximum of 50 students
 *    - Grades must be in the range 0-100
 *    - Only 1D arrays are used (no ArrayList, HashMap, or database)
 *    - All user input is validated so the program never crashes
 * =====================================================================
 */

import java.util.Scanner;

public class StudentGradeManagementSystem {

    // ----- Constants -----
    static final int MAX_STUDENTS = 50;   // the most students we can store
    static final int MIN_GRADE = 0;       // lowest allowed grade
    static final int MAX_GRADE = 100;     // highest allowed grade

    // ----- Parallel 1D arrays that hold all student data -----
    static String[] studentNames = new String[MAX_STUDENTS];
    static int[] studentGrades = new int[MAX_STUDENTS];

    // How many students are currently stored.
    // It is also the index where the NEXT student will be placed.
    static int studentCount = 0;

    // One Scanner shared by the whole program to read keyboard input
    static Scanner input = new Scanner(System.in);

    /**
     * Program starting point. Shows the menu over and over until the
     * user chooses 6 (Exit).
     */
    public static void main(String[] args) {
        System.out.println("Welcome to Student Grade Management System");

        int choice = 0;
        while (choice != 6) {
            displayMenu();
            choice = readMenuChoice();

            // Call the method that matches the user's choice
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    findStudentGrade();
                    break;
                case 4:
                    calculateClassAverage();
                    break;
                case 5:
                    findHighestAndLowest();
                    break;
                case 6:
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                default:
                    // readMenuChoice() only returns 1-6, so we never get here,
                    // but a default case is good practice.
                    System.out.println("Invalid choice! Please enter a number from 1 to 6.");
            }
            System.out.println(); // blank line between actions for readability
        }

        input.close();
    }

    /**
     * Reads one line of keyboard input. If the input stream has closed
     * (for example Ctrl+Z or Ctrl+D, or piped input that ran out), the
     * program exits cleanly instead of throwing an exception.
     *
     * @return the line the user typed
     */
    static String readLine() {
        if (!input.hasNextLine()) {
            System.out.println("\nNo more input. Exiting the program.");
            System.exit(0);
        }
        return input.nextLine();
    }

    /**
     * Prints the list of menu options.
     */
    public static void displayMenu() {
        System.out.println("1. Add Student and Grade");
        System.out.println("2. Display All Students and Grades");
        System.out.println("3. Find a Student's Grade");
        System.out.println("4. Calculate Class Average");
        System.out.println("5. Find Highest and Lowest Grades");
        System.out.println("6. Exit");
    }

    /**
     * Asks for a menu choice and keeps asking until the user types a
     * whole number between 1 and 6. Letters, blanks, decimals, and
     * out-of-range numbers are rejected with a message instead of
     * crashing the program.
     *
     * @return a valid menu choice from 1 to 6
     */
    public static int readMenuChoice() {
        while (true) {
            System.out.print("Enter your choice: ");
            String line = readLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= 1 && choice <= 6) {
                    return choice;
                }
                System.out.println("Invalid choice! Please enter a number from 1 to 6.");
            } catch (NumberFormatException e) {
                // The text could not be turned into a number (e.g. "abc")
                System.out.println("Invalid input! Please enter a number from 1 to 6.");
            }
        }
    }

    /**
     * Option 1: Adds a new student and grade to the parallel arrays.
     * Checks that the list is not full, the name is not blank, the name
     * is not already used, and the grade is a whole number from 0-100.
     */
    public static void addStudent() {
        // Stop early if there is no room left in the arrays
        if (studentCount == MAX_STUDENTS) {
            System.out.println("Cannot add more students. The maximum of "
                    + MAX_STUDENTS + " students has been reached.");
            return;
        }

        // ---- Read and validate the name ----
        String name = "";
        while (name.isEmpty()) {
            System.out.print("Enter student name: ");
            name = readLine().trim();
            if (name.isEmpty()) {
                System.out.println("Invalid name! Name cannot be empty.");
            }
        }

        // Do not allow two students with the same name, otherwise
        // searching by name would be ambiguous
        if (findStudentIndex(name) != -1) {
            System.out.println("A student named " + name + " already exists.");
            return;
        }

        // ---- Read and validate the grade ----
        int grade = readValidGrade();

        // ---- Store the data at the same index in both arrays ----
        studentNames[studentCount] = name;
        studentGrades[studentCount] = grade;
        studentCount++; // one more student is now stored

        System.out.println("Student added successfully.");
    }

    /**
     * Asks for a grade and keeps asking until the user enters a whole
     * number between 0 and 100.
     *
     * @return a valid grade from 0 to 100
     */
    public static int readValidGrade() {
        while (true) {
            System.out.print("Enter student grade: ");
            String line = readLine().trim();
            try {
                int grade = Integer.parseInt(line);
                if (grade >= MIN_GRADE && grade <= MAX_GRADE) {
                    return grade;
                }
                // A number, but outside 0-100 (e.g. 105 or -5)
                System.out.println("Invalid grade! Please enter a value between 0 and 100.");
            } catch (NumberFormatException e) {
                // Not a whole number at all (e.g. "abc" or "8.5")
                System.out.println("Invalid grade! Please enter a whole number between 0 and 100.");
            }
        }
    }

    /**
     * Option 2: Prints every stored student with their grade.
     */
    public static void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("No students have been added yet.");
            return;
        }

        System.out.println("List of Students and Grades:");
        // Only loop up to studentCount; the rest of the array is empty
        for (int i = 0; i < studentCount; i++) {
            System.out.println(studentNames[i] + " - " + studentGrades[i]);
        }
    }

    /**
     * Option 3: Asks for a name and prints that student's grade.
     */
    public static void findStudentGrade() {
        if (studentCount == 0) {
            System.out.println("No students have been added yet.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = readLine().trim();

        int index = findStudentIndex(name);
        if (index == -1) {
            System.out.println("Student \"" + name + "\" was not found.");
        } else {
            // Use the stored spelling of the name for the output
            System.out.println(studentNames[index] + "'s Grade: " + studentGrades[index]);
        }
    }

    /**
     * Linear search through the names array.
     * The comparison ignores upper/lower case, so "bob" finds "Bob".
     *
     * @param name the name to look for
     * @return the index of the student, or -1 if the name is not found
     */
    public static int findStudentIndex(String name) {
        for (int i = 0; i < studentCount; i++) {
            if (studentNames[i].equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Option 4: Adds up all grades and divides by the number of
     * students to print the class average.
     */
    public static void calculateClassAverage() {
        if (studentCount == 0) {
            System.out.println("No students have been added yet.");
            return;
        }

        int sum = 0;
        for (int i = 0; i < studentCount; i++) {
            sum += studentGrades[i];
        }

        // Cast to double so 177 / 2 gives 88.5 instead of 88
        double average = (double) sum / studentCount;

        // Round to 2 decimal places (88.5 stays 88.5, 86.666... becomes 86.67)
        average = Math.round(average * 100.0) / 100.0;

        System.out.println("Class Average: " + average);
    }

    /**
     * Option 5: Finds and prints the student with the highest grade and
     * the student with the lowest grade. If two students tie, the one
     * who was added first is shown.
     */
    public static void findHighestAndLowest() {
        if (studentCount == 0) {
            System.out.println("No students have been added yet.");
            return;
        }

        // Start by assuming the first student is both highest and lowest
        int highestIndex = 0;
        int lowestIndex = 0;

        // Compare every other student against the current best
        for (int i = 1; i < studentCount; i++) {
            if (studentGrades[i] > studentGrades[highestIndex]) {
                highestIndex = i;
            }
            if (studentGrades[i] < studentGrades[lowestIndex]) {
                lowestIndex = i;
            }
        }

        System.out.println("Highest Grade: " + studentNames[highestIndex]
                + " - " + studentGrades[highestIndex]);
        System.out.println("Lowest Grade: " + studentNames[lowestIndex]
                + " - " + studentGrades[lowestIndex]);
    }
}