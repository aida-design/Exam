import java.util.ArrayList;
import java.util.List;

interface TaskAction {
    void execute(List<String> tasks);
}

class PrintTasks implements TaskAction {

    @Override
    public void execute(List<String> tasks) {
        for (String task : tasks) {
            System.out.println(task);
        }
    }
}

class TaskManager {

    private List<String> tasks;

    public TaskManager() {
        tasks = new ArrayList<>();
    }

    public void addTask(String task) {
        tasks.add(task);
    }

    public void removeTask(String task) {
        tasks.remove(task);
    }

    public List<String> getTasks() {
        return tasks;
    }

    public void executeAction(TaskAction action) {
        action.execute(tasks);
    }
}
public class Main {

    public static void main(String[] args) {

        TaskManager manager = new TaskManager();

        manager.addTask("Finish project");
        manager.addTask("Study Java");

        PrintTasks print = new PrintTasks();

        manager.executeAction(print);
    }
}

