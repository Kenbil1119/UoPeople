import java.time.*;
import java.util.*;

public class TaskManager extends Application implements TaskDetails {
    protected final String name;
    protected ArrayList<String> taskList = new ArrayList<>();
    protected LocalDate  dueDate = new LocalDate();
    protected LocalTime dueTime = new LocalTime();
    
    public TaskManager(String studentName) {
        this.name = studentName;
    }

    public String getName() {
        return name;
    }

    // Implements addTask();
    @Override
    public void addTask(String task) {
        taskList.add(task);
        // ApplicationTextField for "%s added to Task"
    }
    
    // Implements setDeadline()
    @Override
    public void setDeadline(String dueDate, String dueTime) throws e {
        this.dueDate = dueDates;
        this.dueTime = dueTime;
    }
}
