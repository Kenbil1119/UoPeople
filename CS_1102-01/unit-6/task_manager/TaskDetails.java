import java.time.*;

interface TaskDetails {
    abstract void addTask(String taskName);
    abstract void setDeadline(String date, String time);
    abstract void markTask(boolean mark);
}
