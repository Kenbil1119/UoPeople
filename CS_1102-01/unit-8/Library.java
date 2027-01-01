import javafx.application.*;
import javafx.scene.*;
import javafx.stage.*;
import javafx.scene.layout.*;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.text.Font;

public class Library extends Application {
	@Override
	public void start(Stage primaryStage) {
		// Create a Book object
		Book book = new Book("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565", 5);

		// Display book details
		System.out.println("Title: " + book.getTitle());
		System.out.println("Author: " + book.getAuthor());
		System.out.println("ISBN: " + book.getIsbn());
		System.out.println("Available: " + book.isAvailable());
		System.out.println("Quantity: " + book.getQuantity());

		// Set up the JavaFX scene (not fully implemented)
		primaryStage.setTitle("Library Application");
		primaryStage.setScene(new Scene(new Group(), 400, 300));
		primaryStage.show();
	}

	public static void main(String[] args) {
		launch();
	}
}