import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Manages the collection of Student records using an ArrayList.
 * Provides CRUD operations, search, sorting via Comparator, and class summary calculations.
 */
public class StudentManager {
    private final ArrayList<Student> students;

    // Comparator to sort students alphabetically by name (case-insensitive)
    public static final Comparator<Student> BY_NAME =
            Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER);

    // Comparator to sort students by marks in descending order (highest first),
    // breaking ties alphabetically by name
    public static final Comparator<Student> BY_MARKS_DESC =
            Comparator.comparingDouble(Student::getMarks).reversed()
                    .thenComparing(BY_NAME);

    // Comparator to sort students by marks in ascending order (lowest first),
    // breaking ties alphabetically by name
    public static final Comparator<Student> BY_MARKS_ASC =
            Comparator.comparingDouble(Student::getMarks)
                    .thenComparing(BY_NAME);

    /**
     * Initializes an empty StudentManager with an ArrayList.
     */
    public StudentManager() {
        this.students = new ArrayList<>();
    }

    /**
     * Checks whether a student ID already exists in the list.
     *
     * @param studentId ID to check
     * @return true if the ID is already taken, false otherwise
     */
    public boolean existsById(int studentId) {
        return findById(studentId) != null;
    }

    /**
     * Adds a new student record if the student ID is unique.
     *
     * @param student student object to add
     * @return true if added successfully, false if a duplicate ID exists
     */
    public boolean addStudent(Student student) {
        if (existsById(student.getStudentId())) {
            return false;
        }
        students.add(student);
        return true;
    }

    /**
     * Searches for a student by their unique ID.
     *
     * @param studentId ID to search for
     * @return matching Student object, or null if not found
     */
    public Student findById(int studentId) {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }
        return null;
    }

    /**
     * Updates fields of an existing student. Passing null keeps the current value.
     *
     * @param studentId ID of the student to update
     * @param newName   new name, or null to keep unchanged
     * @param newCourse new course, or null to keep unchanged
     * @param newYear   new year, or null to keep unchanged
     * @param newMarks  new marks, or null to keep unchanged
     * @return true if the student was found and updated, false otherwise
     */
    public boolean updateStudent(int studentId, String newName, String newCourse,
                                 Integer newYear, Double newMarks) {
        Student student = findById(studentId);
        if (student == null) {
            return false;
        }

        if (newName != null && !newName.isEmpty()) {
            student.setName(newName);
        }
        if (newCourse != null && !newCourse.isEmpty()) {
            student.setCourse(newCourse);
        }
        if (newYear != null) {
            student.setYear(newYear);
        }
        if (newMarks != null) {
            student.setMarks(newMarks);
        }
        return true;
    }

    /**
     * Deletes a student record matching the given ID.
     *
     * @param studentId ID of the student to remove
     * @return true if a record was removed, false if no matching ID was found
     */
    public boolean deleteStudent(int studentId) {
        Student student = findById(studentId);
        if (student == null) {
            return false;
        }
        return students.remove(student);
    }

    /**
     * Returns true if no students are currently stored.
     */
    public boolean isEmpty() {
        return students.isEmpty();
    }

    /**
     * Returns the total number of stored students.
     */
    public int getTotalStudents() {
        return students.size();
    }

    /**
     * Returns a copy of all students in insertion order,
     * or sorted using the provided Comparator if one is given.
     * Returning a copy keeps the original insertion order intact.
     *
     * @param comparator optional Comparator for sorting, or null for insertion order
     * @return list of students
     */
    public List<Student> getStudents(Comparator<Student> comparator) {
        List<Student> result = new ArrayList<>(students);
        if (comparator != null) {
            result.sort(comparator);
        }
        return result;
    }

    /**
     * Calculates the average marks across all students.
     *
     * @return class average, or 0.0 if the list is empty
     */
    public double calculateAverageMarks() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Student student : students) {
            total += student.getMarks();
        }
        return total / students.size();
    }

    /**
     * Returns up to the top three students sorted by marks (highest first).
     *
     * @return list containing 0 to 3 top-performing students
     */
    public List<Student> getTopThreeStudents() {
        List<Student> sorted = getStudents(BY_MARKS_DESC);
        int limit = Math.min(3, sorted.size());
        return new ArrayList<>(sorted.subList(0, limit));
    }
}
