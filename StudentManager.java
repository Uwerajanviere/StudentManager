import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class StudentManager {


    public void addStudent(Map<Integer, String> students, int studentId, String name) {

        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID cannot be negative or zero!");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty or null!");
        }

        students.put(studentId, name);
        System.out.println("Student added: ID = " + studentId + ", Name = " + name);
    }

    public Map<Integer, String> sortStudents(Map<Integer, String> students) {
        if (students == null) {
            throw new NullPointerException("Student map is null!");
        }

        TreeMap<Integer, String> sorted = new TreeMap<>(students);
        System.out.println("Students sorted by ID.");
        return sorted;
    }

    public void searchStudent(Map<Integer, String> students, int studentId) {
        if (students.containsKey(studentId)) {
            System.out.println("Student found: ID = " + studentId +
                    ", Name = " + students.get(studentId));
        } else {
            System.out.println("Student with ID " + studentId + " not found.");
        }
    }

    public void removeStudent(Map<Integer, String> students, int studentId) {
        if (students.containsKey(studentId)) {
            students.remove(studentId);
            System.out.println("Student removed with ID: " + studentId);
        } else {
            System.out.println("Cannot remove. Student not found.");
        }
    }

    public void findStudentWithHighestId(Map<Integer, String> students) {
        if (students.isEmpty()) {
            throw new IllegalArgumentException("Student list is empty!");
        }

        TreeMap<Integer, String> tree = new TreeMap<>(students);
        int highestId = tree.lastKey();
        System.out.println("Highest ID student: ID = " + highestId +
                ", Name = " + tree.get(highestId));
    }

    public void findStudentWithLowestId(Map<Integer, String> students) {
        if (students.isEmpty()) {
            throw new IllegalArgumentException("Student list is empty!");
        }

        TreeMap<Integer, String> tree = new TreeMap<>(students);
        int lowestId = tree.firstKey();
        System.out.println("Lowest ID student: ID = " + lowestId +
                ", Name = " + tree.get(lowestId));
    }
}
