import java.io.*;
import java.util.ArrayList;

public class ToDoList {
    private ArrayList<Task> tasks = new ArrayList<>();

    public void addTask(String title, String description) {
        tasks.add(new Task(title, description));
    }

    public boolean updateTask(int index, String newTitle, String newDescription) {
        if (index < 0 || index >= tasks.size()) return false;
        Task t = tasks.get(index);
        t.setTitle(newTitle);
        t.setDescription(newDescription);
        return true;
    }

    public boolean markCompleted(int index) {
        if (index < 0 || index >= tasks.size()) return false;
        tasks.get(index).setCompleted(true);
        return true;
    }

    public boolean deleteTask(int index) {
        if (index < 0 || index >= tasks.size()) return false;
        tasks.remove(index);
        return true;
    }

    public void displayTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (int i = 0; i < tasks.size(); i++) {
            System.out.println(i + ": " + tasks.get(i));
        }
    }

    public void displayCompletedTasks() {
        boolean any = false;
        for (Task t : tasks) {
            if (t.isCompleted()) {
                System.out.println(t);
                any = true;
            }
        }
        if (!any) System.out.println("No completed tasks.");
    }

    public void saveToFile(String filename) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(tasks);
            System.out.println("Tasks saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    public void loadFromFile(String filename) {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            tasks = (ArrayList<Task>) in.readObject();
            System.out.println("Tasks loaded successfully.");
        } catch (Exception e) {
            System.out.println("Could not load tasks: " + e.getMessage());
        }
    }
}
