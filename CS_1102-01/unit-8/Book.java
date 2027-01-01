public class Book {
	private final String title;
	private final String author;
	private final String isbn;
	private boolean available;
	private int quantity;

	// Initializer constructor
	public Book(String title, String author, String isbn, int quantity) {
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.quantity = quantity;	
		this.available = true;
	}

	public Book(String title, String author, String isbn) {
		this.title = title;
		this.author = author;
		this.isbn = isbn;
		this.quantity = 1;
		this.available = true;
	}

	// Setters
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public void setAvailable(boolean available) {
		this.available = available;
		if (!available) {
			this.quantity = 0;
		}
	}

	// Getters
	public String getTitle() {
		return title;
	}
	public String getAuthor() {
		return author;
	}
	public String getIsbn() {
		return isbn;
	}
	public boolean isAvailable() {
		return available;
	}
	public int getQuantity() {
		return quantity;
	}
}