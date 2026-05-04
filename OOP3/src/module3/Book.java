package module3;

// Book class to represent a library book
public class Book {

	// Private class members
	private String bookTitle;
	private String author;
	private int publicationYear;
	private boolean isAvailable;
	
	// Constructor that accepts bookTitle, author and publicationYear
	public Book(String bookTitle, String author, int publicationYear) {
		this.bookTitle = bookTitle;
		this.author = author;
		this.publicationYear = publicationYear;
		this.isAvailable = true; // Default value - when a book is added, it's available
	}
	
	// Public getter methods
	public String getBookTitle() {
		return this.bookTitle;
	}
	
	public String getAuthor() {
		return this.author;
	}
	
	public int getPublicationYear() {
		return this.publicationYear;
	}
	
	public boolean getIsAvailable() {
		return this.isAvailable;
	}
	
	// Public setter methods
	// We generally don't allow changing the title, author or year once a book is created
	
	// Methods to check out and return a book
	public boolean checkOut() {
		if(isAvailable) {
			isAvailable = false;
			return true; // Successfully checked out
		}
		return false; // Book was not available
	}
	
	public boolean returnBook() {
		if(!isAvailable) {
			isAvailable = true;
			return true; // Successfully returned
		}
		return false; // Book was not checked out
	}
	
	@Override
	public String toString() {
		return "Title: " + this.bookTitle + ", Author: " + this.author
				+ ", Publication Year: " + this.publicationYear 
				+ ", Is Available: " + (this.isAvailable ? "Available" : "Checked Out");
	}
}
