/**
 * Represents a single student record in the Console Student Records App.
 * Demonstrates encapsulation using private fields with public getters and setters.
 */
public class Student {
    private int studentId;
    private String name;
    private String course;
    private int year;
    private double marks;

    /**
     * Constructs a new Student object with all required details.
     *
     * @param studentId unique positive numeric ID for the student
     * @param name      full name of the student
     * @param course    course or program the student is enrolled in
     * @param year      current academic year (1 to 6)
     * @param marks     marks scored by the student (0 to 100)
     */
    public Student(int studentId, String name, String course, int year, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.year = year;
        this.marks = marks;
    }

    // --- Getters and Setters ---

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Course cannot be empty.");
        }
        this.course = course.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1 || year > 6) {
            throw new IllegalArgumentException("Year must be between 1 and 6.");
        }
        this.year = year;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        this.marks = marks;
    }

    /**
     * Returns a formatted table row representing this student.
     *
     * @return aligned single-line summary string
     */
    public String toTableRow() {
        return String.format("%-8d | %-20s | %-18s | %-4d | %6.2f",
                studentId,
                truncate(name, 20),
                truncate(course, 18),
                year,
                marks);
    }

    /**
     * Shortens a string with "..." if it exceeds the maximum column width.
     */
    private String truncate(String text, int maxLength) {
        if (text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength - 3) + "...";
    }

    @Override
    public String toString() {
        return String.format("Student ID: %d | Name: %s | Course: %s | Year: %d | Marks: %.2f",
                studentId, name, course, year, marks);
    }
}
