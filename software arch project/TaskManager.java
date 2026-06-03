import java.util.ArrayList;
import java.util.List;

public class TaskManager {

    private List<Task> tasks = new ArrayList<>();
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void notifyObservers(String message) {

        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void addTask(Task task) {

        tasks.add(task);

        notifyObservers(
                "New "
                        + task.getType()
                        + " added: "
                        + task.getTitle()
        );
    }

    public void removeTask(Task task) {

        tasks.remove(task);

        notifyObservers(
                task.getTitle()
                        + " removed."
        );
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public int getTotalTasks() {
        return tasks.size();
    }

    public int getCompletedTasks() {

        int count = 0;

        for (Task task : tasks) {

            if (task.isCompleted()) {
                count++;
            }
        }

        return count;
    }

    public int getPendingTasks() {
        return getTotalTasks() - getCompletedTasks();
    }

    public String getCompletedTaskNames() {

        StringBuilder sb =
                new StringBuilder();

        for (Task task : tasks) {

            if (task.isCompleted()) {

                sb.append(task.getTitle())
                        .append("\n");
            }
        }

        if (sb.length() == 0) {
            return "None";
        }

        return sb.toString();
    }
}