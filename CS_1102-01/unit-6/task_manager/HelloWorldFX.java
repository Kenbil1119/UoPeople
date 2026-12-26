import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.application.Platform;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.text.Font;
import java.util.Scanner;

public class HelloWorldFX extends Application {
    public void start(Stage stage) {
        Font fontSize = new Font(12);
        Label message = new Label("First FX Application!");
        Label programName = new Label("Task Manager");
        programName.setFont(fontSize);
        message.setFont(fontSize);
        Button addTaskButton = new Button("Add Task");
        addTaskButton.setOnAction( evt -> message.setText("New Task Added Successfully!"));
        Button goodbyeButton = new Button("Say Goodbye");
        goodbyeButton.setOnAction( evt -> message.setText("Goodbye!!") );
        Button quitButton = new Button("Quit");
        quitButton.setOnAction( evt -> Platform.exit() );
        HBox buttonBar = new HBox( 20, addTaskButton, goodbyeButton, quitButton );
        buttonBar.setAlignment(Pos.CENTER);

        // Arrange scene components to layout with BorderPane.
        BorderPane root = new BorderPane();
        root.setTop(programName);
        root.setCenter(message);
        root.setBottom(buttonBar);

        // Create Display scene
        Scene scene = new Scene(root, 500, 1000);
        // Stage the scene to Window
        stage.setScene(scene);
        stage.setTitle("Unit 6: Assignment");
        stage.show(); // Show stage
    } // end start();

    public static void main(String[] args) {
        launch(); // Run this Application.
    }

    // Implements addTask() method from interface
   /*  @Override
    public String addTask() {
        String taskName;
        
        Scanner input = new Scanner(System.in);
        System.out.println("Please, Enter the task you want to add\n[Task] ");
        taskName = input.nextLine();

        return ("New Task added succefully.");
    } */
} // end class HelloWorldFX
