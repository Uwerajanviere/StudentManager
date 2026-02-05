import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        StudentManager manager = new StudentManager();
        Map<Integer, String> students = new HashMap<>();

        try {

            manager.addStudent(students, 1, "Alice");
            manager.addStudent(students, 3, "Bob");
            manager.addStudent(students, 2, "Charlie");


            manager.addStudent(students, -1, "David");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {

            manager.addStudent(students, 4, "");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {

            manager.addStudent(students, 5, null);

        } catch (NullPointerException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        manager.searchStudent(students, 2);
        manager.searchStudent(students, 10);

        manager.removeStudent(students, 3);
        manager.removeStudent(students, 10);

        try {

            manager.findStudentWithHighestId(students);
            manager.findStudentWithLowestId(students);

            Map<Integer, String> sorted = manager.sortStudents(students);
            System.out.println("Sorted students: " + sorted);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Student management process completed.");
        }
    }
}
