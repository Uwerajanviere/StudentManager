import java.util.ArrayList;
import java.util.Collections;

public class GradeManager {

    ArrayList<Integer> grades = new ArrayList<>();


    public void addGrade(int grade) {
        if (grade < 0 || grade > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100");
        }
        grades.add(grade);
    }


    public void sortGrades() {
        Collections.sort(grades);
    }


    public void searchGrade(int grade) {
        if (grades.contains(grade)) {
            System.out.println(grade + " was found");
        } else {
            System.out.println(grade + " was not found");
        }
    }


    public double calculateAverage() {
        if (grades.isEmpty()) {
            throw new IllegalArgumentException("Cannot calculate average of empty list");
        }

        int sum = 0;
        for (int grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }


    public int getHighestGrade() {
        if (grades.isEmpty()) {
            throw new IllegalArgumentException("No grades available");
        }
        return Collections.max(grades);
    }


    public int getLowestGrade() {
        if (grades.isEmpty()) {
            throw new IllegalArgumentException("No grades available");
        }
        return Collections.min(grades);
    }
}
