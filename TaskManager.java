import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class TaskManager {

    ArrayList<String> tasksArray = new ArrayList<>();
    LinkedList<String> tasksList = new LinkedList<>();

    public void addTask(String task) {
        if (task == null || task.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid task!");
        }
        tasksArray.add(task);
        tasksList.add(task);
        System.out.println("Task added: " + task);
    }

    public void sortTasks() {
        Collections.sort(tasksArray);
        Collections.sort(tasksList);
        System.out.println("Tasks sorted.");
    }

    public void searchTask(String task) {
        if (tasksArray.contains(task)) {
            System.out.println("Task found at index: " + tasksArray.indexOf(task));
        } else {
            System.out.println("Task not found.");
        }
    }

    public void removeTask(String task) {
        if (tasksArray.remove(task)) {
            tasksList.remove(task);
            System.out.println("Task removed: " + task);
        } else {
            System.out.println("Task not found, cannot remove.");
        }
    }

    public String getLongestTask() {
        if (tasksArray.isEmpty()) {
            throw new IllegalArgumentException("Task list is empty");
        }

        String longest = tasksArray.get(0);
        for (String task : tasksArray) {
            if (task.length() > longest.length()) {
                longest = task;
            }
        }
        return longest;
    }

    public String getTaskByIndex(int index) {
        try {
            return tasksArray.get(index);
        } catch (IndexOutOfBoundsException e) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }
}
