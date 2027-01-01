public interface BookManagement {
	void addBook(Book book);
	void removeBook(String isbn);
	Book searchBookByTitle(String title);
	Book searchBookByAuthor(String author);	

}