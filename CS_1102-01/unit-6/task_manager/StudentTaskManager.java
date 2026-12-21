import javafx.application.*;
import javafx.scene.*;
import javafx.stage.Stage;

public class StudentTaskManager extends Application{
    public void start(Stage homePage) {
        String studentName = "Usman";
        Label message = new Label(greet -> {System.out.printf("Welcome %s!", studentName);});
    }
}
