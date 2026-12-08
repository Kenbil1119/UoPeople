import java.util.*;

// Class definition
public class RecordBook {
    private String bookTitle; // Class member
    private String bookAuthor; // Class member
    private String publishYear; // Class member
    String quantity; // Class member
    
    // 1st Method definition (constructor 1).
    public RecordBook(String[] bookInfoArray)
    {
        bookTitle = bookInfoArray[0];
        bookAuthor = bookInfoArray[1];
        publishYear = bookInfoArray[2];
        quantity = bookInfoArray[3];
    }

    // Methods definition (Behaviors)
    public void printInfo() {
        System.out.println("Book Title: "+bookTitle);
        System.out.println("Author Name: "+bookAuthor);
        System.out.println("Publication Year: "+publishYear);
        System.out.println("Available: "+quantity);
    }
    public void printTitle() {
        System.out.println(bookTitle);
    }
    public void printAuthor() {
        System.out.println(bookAuthor);
    }
    public void printYear() {
        System.out.println(publishYear);
    }
    public void printQuantity() {
        System.out.println(quantity);
    }

    // Further method to save the bookInfoArray into a file.
}

