/*
 * =====================================================================
 *  Project : Student Grade Management System
 *  Course  : CS155 - Fall 2026 - Final Project
 *  Group members: Mohammad Arfatul Islam Tanha, Bryce Wheetley,
 *            Kourtney Stewart, Abdulaziz M Y A Gholoum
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
 *    - Invalid entries and closed input are handled gracefully
 * =====================================================================
 */

import java.util.Scanner;

public class StudentGradeManagementSystem {

    // ----- Constants -----
    static final int MAX_STUDENTS = 50;   // the most students we can store
    static final double MIN_GRADE = 0.0;       // lowest allowed grade
    static final double MAX_GRADE = 100.0; // highest allowed grade
    static final int DECIMAL_PLACES = 2;

    // ----- Parallel 1D arrays that hold all student data -----
    static String[] studentNames = new String[MAX_STUDENTS];
    static double[] studentGrades = new double[MAX_STUDENTS];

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
     * is not already used, and the grade is a number from 0-100 (decimals allowed).
     */

    public static void addStudent() {
        // Checks if the student limit has been reached
        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Cannot add more students. The limit of 50 has been reached.");
            return;
        }

        String name = getStudentName();

        // Checks if the student already exists
        if (findStudentIndex(name) != -1) {
            System.out.println("A student named " + name + " already exists.");
            return;
        }

        double grade = readValidGrade();

        // Stores the name and grade in the parallel arrays
        studentNames[studentCount] = name;
        studentGrades[studentCount] = grade;
        studentCount++;

        System.out.println("Student added successfully.");
    }

    private static String getStudentName() {
        while (true) {
            System.out.print("Enter student name: ");
            String name = readLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Invalid input! Name cannot be blank.");
        }
    }

    /**
     * Asks for a grade and keeps asking until the user enters a
     * number between 0 and 100. Rounds grades to two decimal places.
     *
     * @return a valid grade from 0 to 100
     */

    public static double readValidGrade() {
        while (true) {
            System.out.print("Enter student grade: ");
            String text = readLine().trim();

            double grade;

            try {
                grade = Double.parseDouble(text);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
                continue;
            }

            if (grade >= MIN_GRADE && grade <= MAX_GRADE) {
                return roundToPlaces(grade);
            }

            System.out.println("Invalid grade! Please enter a value between 0 and 100.");
        }
    }

    // Rounds grades to two decimal places
    private static double roundToPlaces(double value) {
        double factor = Math.pow(10, DECIMAL_PLACES);
        return Math.round(value * factor) / factor;
    }

    /**
     * Option 2: Prints every stored student with their grade.
     */

    public static void displayAllStudents() {
        // Checks if any students have been added
        if (studentCount == 0) {
            System.out.println("No students have been added yet.");
            return;
        }

        System.out.println("List of Students and Grades:");
        System.out.println("------------------------------");

        // Displays each student's name and grade
        for (int i = 0; i < studentCount; i++) {
            System.out.println(studentNames[i] + " - " + studentGrades[i]);
        }

        // Displays the total number of students
        System.out.println("------------------------------");
        System.out.println("Total Students: " + studentCount);

    }

    /**
     * Option 3: Asks for a name and prints that student's grade.
     */

    public static void findStudentGrade() {
        // Checks if there are students to search for
        if (studentCount == 0) {
            System.out.println("No students have been added yet.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = readLine().trim();

        // Makes sure the user enters a name
        while (name.isEmpty()) {
            System.out.println("Invalid input! Name cannot be empty.");
            System.out.print("Enter student name: ");
            name = readLine().trim();
        }

        // Searches for the student's name
        int index = findStudentIndex(name);

        if (index == -1) {
            System.out.println("Student \"" + name + "\" was not found.");
            System.out.println("Please check the spelling and try again.");
        } else {
            System.out.println(studentNames[index] + "'s Grade: "
                + studentGrades[index]);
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
        // Checks if any grades have been entered
        if (studentCount == 0) {
            System.out.println("No students available.");
        } else {
            double sum = 0;

            // Adds all student grades together
            for (int i = 0; i < studentCount; i++) {
                sum += studentGrades[i];
            }

            double average = sum / studentCount;
            System.out.println("Class Average: " + roundToPlaces(average));
        }
    }

    /**
     * Option 5: Finds and prints the student with the highest grade and
     * the student with the lowest grade. If two students tie, the one
     * who was added first is shown.
     */

    public static void findHighestAndLowest() {
        if (studentCount == 0) {
            System.out.println("No students available.");
        } else {
            int highestIdx = 0;
            int lowestIdx = 0;

            // Finds the highest and lowest grades
            for (int i = 1; i < studentCount; i++) {
                if (studentGrades[i] > studentGrades[highestIdx]) {
                    highestIdx = i;
                }

                if (studentGrades[i] < studentGrades[lowestIdx]) {
                    lowestIdx = i;
                }
            }

            System.out.println("Highest Grade: " + studentNames[highestIdx]
                + " - " + studentGrades[highestIdx]);

            System.out.println("Lowest Grade: " + studentNames[lowestIdx]
                + " - " + studentGrades[lowestIdx]);

        }
    }
}
