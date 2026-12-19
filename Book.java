
public class Book {

	private int bookId; // private - restrict the another class direct access.
	private String bookName;
	private String authorName;
	private boolean available; // Check the availability of the book.

	// Constructor
	public Book(int bookId, String bookName, String authorName) { // Initializing the object when its called.
		this.bookId = bookId;
		this.bookName = bookName;
		this.authorName = authorName;
		this.available = true;
	}

	// Getters
	public int getBookId() {
		return bookId;
	}

	public String getBookName() {
		return bookName;
	}

	public String getAuthorName() {
		return authorName;
	}

	// Set Availability
	public void setAvailable(boolean available) {
		this.available = available;
	}

	// Check Availability
	public boolean isAvailable() {
		return available;
	}

	// Display Book Details
	public void displayBook() {
		System.out.println("Book ID       : " + bookId);
		System.out.println("Book Name     : " + bookName);
		System.out.println("Author Name   : " + authorName);
		System.out.println("Availability  : " + (available ? "Available" : "Issued"));
		System.out.println("--------------------------------");
	}
}
