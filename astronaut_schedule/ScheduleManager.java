import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ScheduleManager {
    private static ScheduleManager instance;
    private List<Task> tasks;

    private ScheduleManager() {
        tasks = new ArrayList<>();
    }

    public static ScheduleManager getInstance() {
        if (instance == null) {
            instance = new ScheduleManager();
        }
        return instance;
    }

    public String addTask(String description, String startTime, String endTime, String priority) {
        Task newTask = TaskFactory.createTask(description, startTime, endTime, priority);
        if (isConflicting(newTask)) {
            Logger.log("Error: Task conflicts with existing task '" + getConflictingTask(newTask).getDescription() + "'.");
            return "Error: Task conflicts with existing task '" + getConflictingTask(newTask).getDescription() + "'.";
        }
        tasks.add(newTask);
        Collections.sort(tasks, Comparator.comparing(Task::getStartTime));
        Logger.log("Task added successfully: " + newTask);
        return "Task added successfully. No conflicts.";
    }

    public String removeTask(String description) {
        for (Task task : tasks) {
            if (task.getDescription().equals(description)) {
                tasks.remove(task);
                Logger.log("Task removed successfully: " + task);
                return "Task removed successfully.";
            }
        }
        Logger.log("Error: Task not found.");
        return "Error: Task not found.";
    }

    public String viewTasks() {
        if (tasks.isEmpty()) {
            return "No tasks scheduled for the day.";
        }
        StringBuilder sb = new StringBuilder();
        for (Task task : tasks) {
            sb.append(task.toString()).append("\n");
        }
        return sb.toString();
    }

    private boolean isConflicting(Task newTask) {
        for (Task task : tasks) {
            if (newTask.getStartTime().isBefore(task.getEndTime()) && newTask.getEndTime().isAfter(task.getStartTime())) {
                return true;
            }
        }
        return false;
    }

    private Task getConflictingTask(Task newTask) {
        for (Task task : tasks) {
            if (newTask.getStartTime().isBefore(task.getEndTime()) && newTask.getEndTime().isAfter(task.getStartTime())) {
                return task;
            }
        }
        return null;
    }
}
