package Collection1;

public class Book {
	private String author;
	private String book;
	private int year;
	private String ISBN;

	public Book(String book, String author, int year, String ISBN) {
	    this.book = book;
	    this.author = author;
	    this.year = year;
	    this.ISBN = ISBN;
	}
	public String getAuthor() {
		return author;
	}
	public String getBook() {
		return book;
	}
	public int getYear() {
		return year;
	}
	public String getISBN() {
		return ISBN;
	}
	public String toString() {
		return "author: "+author+", "+"Book: "+book+", "+"year: "+year+", "+"ISBN: "+ISBN;
	}

}
