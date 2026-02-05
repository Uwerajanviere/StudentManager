public class Main {
    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        try {
            manager.addTask("Study Java");
            manager.addTask("Write assignment");
            manager.addTask("Prepare presentation");

            manager.addTask("");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Task input process finished.\n");
        }

        manager.sortTasks();

        manager.searchTask("Study Java");
        manager.searchTask("Go shopping");

        manager.removeTask("Write assignment");
        manager.removeTask("Sleep");

        try {

            System.out.println("Longest task: " + manager.getLongestTask());

            System.out.println("Task at index 1: " + manager.getTaskByIndex(1));

            System.out.println(manager.getTaskByIndex(5));

        } catch (IndexOutOfBoundsException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
