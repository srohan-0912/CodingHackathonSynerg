package Collection1;

public class LibraryMain {
public static void main(String[] args) {
	
	LibraryDetails lib=new LibraryDetails();
	// Adding books
	
    lib.addBook(new Book("Java Basics", "James", 2020, "111"));
    lib.addBook(new Book("Advanced Java", "James", 2021, "111"));
    lib.addBook(new Book("Python", "Guido", 2020, "222"));
    lib.addBook(new Book("C Programming", "Dennis", 2019, "333"));
    
    // Find Book By Author
    System.out.println("Book by James");
    for(Book b:lib.findAuthor("James")) {
    	System.out.println(b);
    }
    
    //Find Year
    System.out.println("Find year");
    for(Book b:lib.findYear(2020)) {
    	System.out.println(b);
    }
}
}
