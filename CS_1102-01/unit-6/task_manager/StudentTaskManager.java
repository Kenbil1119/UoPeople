import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class StudentTaskManager extends TaskManager {
    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage stage) {

        Button button = new Button("Click Me!");
        Button loginButton = new Button("Login");
        loginButton.setOnAction(event -> 
                loginButton.setText("Welcome back Usman!")
                );
        StackPane login = new StackPane(loginButton);
        
        button.setOnAction(event ->
            button.setText("JavaFX is working!")
            );

        StackPane root = new StackPane(button);

        Scene button1 = new Scene(root, 400, 300);
        Scene button2 = new Scene(login, 400, 300);

        stage.setTitle("JavaFX on Android");
        stage.setScene(button1);
        stage.show();
        stage.setScene(button2);
        stage.show();
    }
}
