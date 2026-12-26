import java.time.*;
import jaav.util.*;

public class TaskManager extends Application implements TaskDetails {
    protected final String name;
    protected var taskList = new ArrayList<String>;
    protected var dueDate = new LocalDate();
    private var dueTime = new LocalTime()
    
    public TaskManager(String studentName) {
        this.name = studentName;
    }

    public String getName() {
        return name;
    }

    // Implements addTask();
    @Overide
    public addTask(String task) {
        taskList.add(task);
        // ApplicationTextField for "%s added to Task";
    }
    
    // Implements setDeadline()
    @Overide
    public setDeadline(String dueDate, String dueTimei) thrown e {
        this.dueDate = dueDate;
        this.dueTime = dueTime;
    }
}
