public class Main {
    public static void main(String[] args) {

        GradeManager manager = new GradeManager();

        try {

            manager.addGrade(80);
            manager.addGrade(90);
            manager.addGrade(70);


            manager.addGrade(150);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Grade input process completed.");
        }


        manager.sortGrades();
        System.out.println("Grades sorted.");

        manager.searchGrade(90);
        manager.searchGrade(50);

        try {

            System.out.println("Average grade: " + manager.calculateAverage());


            System.out.println("Highest grade: " + manager.getHighestGrade());
            System.out.println("Lowest grade: " + manager.getLowestGrade());

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }


        try {
            int[] test = {1, 2, 3};
            System.out.println(test[5]); 
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error occurred.");
        }
    }
}
