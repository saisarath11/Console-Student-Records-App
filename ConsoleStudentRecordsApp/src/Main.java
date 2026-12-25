import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point for the Console Student Records App.
 * Runs a menu-driven loop allowing users to manage student records cleanly.
 */
public class Main {
    private static final int MIN_YEAR = 1;
    private static final int MAX_YEAR = 6;
    private static final double MIN_MARKS = 0.0;
    private static final double MAX_MARKS = 100.0;

    private final StudentManager manager;
    private final InputHelper input;

    public Main(Scanner scanner) {
        this.manager = new StudentManager();
        this.input = new InputHelper(scanner);
    }

    public static void main(String[] args) {
        // try-with-resources ensures Scanner is closed properly when the program exits
        try (Scanner scanner = new Scanner(System.in)) {
            Main app = new Main(scanner);
            app.run();
        }
    }

    /**
     * Main application loop that displays the menu and dispatches user choices.
     */
    public void run() {
        System.out.println("==========================================");
        System.out.println("   Welcome to Console Student Records App ");
        System.out.println("==========================================");

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = input.readIntInRange("Enter your choice (1-7): ", 1, 7);
            System.out.println();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    listAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    displayClassSummary();
                    break;
                case 7:
                    System.out.println("Thank you for using Console Student Records App. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("  [Error] Invalid option. Please select 1 to 7.");
            }
            System.out.println();
        }
    }

    /**
     * Prints the main menu options.
     */
    private void displayMenu() {
        System.out.println("--------------- MAIN MENU ----------------");
        System.out.println("1. Add Student");
        System.out.println("2. List All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Display Class Summary");
        System.out.println("7. Exit");
        System.out.println("------------------------------------------");
    }

    /**
     * Collects validated student details and adds a new record.
     */
    private void addStudent() {
        System.out.println("--- Add New Student ---");

        // Keep prompting until a unique positive ID is entered
        int studentId;
        while (true) {
            studentId = input.readPositiveInt("Enter Student ID: ");
            if (manager.existsById(studentId)) {
                System.out.printf("  [Error] Student ID %d already exists. Please use a unique ID.%n", studentId);
            } else {
                break;
            }
        }

        String name = input.readNonEmptyString("Enter Name: ");
        String course = input.readNonEmptyString("Enter Course: ");
        int year = input.readIntInRange("Enter Year (1-6): ", MIN_YEAR, MAX_YEAR);
        double marks = input.readDoubleInRange("Enter Marks (0-100): ", MIN_MARKS, MAX_MARKS);

        Student student = new Student(studentId, name, course, year, marks);
        if (manager.addStudent(student)) {
            System.out.println("\n  [Success] Student added successfully!");
            System.out.println("  " + student);
        } else {
            System.out.println("\n  [Error] Could not add student due to duplicate ID.");
        }
    }

    /**
     * Displays all student records, with optional sorting by name or marks using Comparator.
     */
    private void listAllStudents() {
        System.out.println("--- List All Students ---");
        if (manager.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("Choose display order:");
        System.out.println("  1. Default (Order Added)");
        System.out.println("  2. Sort by Name (A-Z)");
        System.out.println("  3. Sort by Marks (High to Low)");
        System.out.println("  4. Sort by Marks (Low to High)");
        int sortChoice = input.readIntInRange("Select option (1-4): ", 1, 4);

        Comparator<Student> comparator = null;
        String label = "Default Order";
        switch (sortChoice) {
            case 2:
                comparator = StudentManager.BY_NAME;
                label = "Sorted by Name (A-Z)";
                break;
            case 3:
                comparator = StudentManager.BY_MARKS_DESC;
                label = "Sorted by Marks (High to Low)";
                break;
            case 4:
                comparator = StudentManager.BY_MARKS_ASC;
                label = "Sorted by Marks (Low to High)";
                break;
            default:
                break;
        }

        List<Student> list = manager.getStudents(comparator);
        System.out.printf("%nShowing %d student(s) [%s]:%n", list.size(), label);
        printStudentTable(list);
    }

    /**
     * Searches for and displays a single student by their ID.
     */
    private void searchStudentById() {
        System.out.println("--- Search Student by ID ---");
        if (manager.isEmpty()) {
            System.out.println("No student records available to search.");
            return;
        }

        int studentId = input.readPositiveInt("Enter Student ID to search: ");
        Student student = manager.findById(studentId);
        if (student == null) {
            System.out.printf("  [Info] No student found with ID %d.%n", studentId);
        } else {
            System.out.println("\n  [Found]");
            System.out.println("  " + student);
        }
    }

    /**
     * Updates an existing student's details. Pressing Enter leaves a field unchanged.
     */
    private void updateStudent() {
        System.out.println("--- Update Student ---");
        if (manager.isEmpty()) {
            System.out.println("No student records available to update.");
            return;
        }

        int studentId = input.readPositiveInt("Enter Student ID to update: ");
        Student existing = manager.findById(studentId);
        if (existing == null) {
            System.out.printf("  [Info] No student found with ID %d.%n", studentId);
            return;
        }

        System.out.println("\nCurrent record:");
        System.out.println("  " + existing);
        System.out.println("\nPress Enter to keep the current value for any field.");

        String newName = input.readOptionalString("New Name [" + existing.getName() + "]: ");
        String newCourse = input.readOptionalString("New Course [" + existing.getCourse() + "]: ");
        Integer newYear = input.readOptionalIntInRange(
                "New Year (1-6) [" + existing.getYear() + "]: ", MIN_YEAR, MAX_YEAR);
        Double newMarks = input.readOptionalDoubleInRange(
                String.format("New Marks (0-100) [%.2f]: ", existing.getMarks()), MIN_MARKS, MAX_MARKS);

        boolean updated = manager.updateStudent(
                studentId,
                newName.isEmpty() ? null : newName,
                newCourse.isEmpty() ? null : newCourse,
                newYear,
                newMarks
        );

        if (updated) {
            System.out.println("\n  [Success] Student record updated!");
            System.out.println("  " + existing);
        } else {
            System.out.println("\n  [Error] Failed to update student record.");
        }
    }

    /**
     * Deletes a student record after asking for user confirmation.
     */
    private void deleteStudent() {
        System.out.println("--- Delete Student ---");
        if (manager.isEmpty()) {
            System.out.println("No student records available to delete.");
            return;
        }

        int studentId = input.readPositiveInt("Enter Student ID to delete: ");
        Student existing = manager.findById(studentId);
        if (existing == null) {
            System.out.printf("  [Info] No student found with ID %d.%n", studentId);
            return;
        }

        System.out.println("\nRecord selected for deletion:");
        System.out.println("  " + existing);
        boolean confirmed = input.readConfirmation("Are you sure you want to delete this student? (y/n): ");
        if (!confirmed) {
            System.out.println("  [Cancelled] Deletion aborted.");
            return;
        }

        if (manager.deleteStudent(studentId)) {
            System.out.printf("  [Success] Student with ID %d has been deleted.%n", studentId);
        } else {
            System.out.println("  [Error] Failed to delete student record.");
        }
    }

    /**
     * Displays the total number of students, class average marks, and top three students.
     */
    private void displayClassSummary() {
        System.out.println("--- Class Summary ---");
        if (manager.isEmpty()) {
            System.out.println("No student records available to summarize.");
            return;
        }

        int total = manager.getTotalStudents();
        double average = manager.calculateAverageMarks();
        List<Student> topThree = manager.getTopThreeStudents();

        System.out.printf("Total Students : %d%n", total);
        System.out.printf("Class Average  : %.2f%n", average);
        System.out.printf("%nTop %d Student(s) by Marks:%n", topThree.size());
        System.out.println("------------------------------------------------------------------");
        int rank = 1;
        for (Student student : topThree) {
            System.out.printf("  #%d | ID: %-6d | %-20s | %-15s | %.2f%n",
                    rank++,
                    student.getStudentId(),
                    student.getName(),
                    student.getCourse(),
                    student.getMarks());
        }
        System.out.println("------------------------------------------------------------------");
    }

    /**
     * Prints a formatted table of students.
     */
    private void printStudentTable(List<Student> list) {
        String separator = "---------------------------------------------------------------------";
        System.out.println(separator);
        System.out.printf("%-8s | %-20s | %-18s | %-4s | %6s%n",
                "ID", "Name", "Course", "Year", "Marks");
        System.out.println(separator);
        for (Student student : list) {
            System.out.println(student.toTableRow());
        }
        System.out.println(separator);
    }
}
