package Collection1;
import java.util.*;
public class LibraryDetails {


    // key = ISBN, value = list of books with same ISBN
    private Map<String, List<Book>> map = new HashMap<>();

    //1.Add Book
    public void addBook(Book b) {
    	map.putIfAbsent(b.getISBN(), new ArrayList<>());
    	map.get(b.getISBN()).add(b);
    }
	//2.Find Book By Author 
    public List<Book> findAuthor(String author){
    	List<Book> res=new ArrayList<>();
    	for(List<Book> list:map.values()) {
    	for(Book b:list) {
    		if(b.getAuthor().equalsIgnoreCase(author)) {
    			res.add(b);
    		}
    	}
    	}
    	return res;
    }
    //3.Find by year
    public List<Book> findYear(int year){
    	List<Book> res=new ArrayList<>();
    	for(List<Book> list:map.values()) {
    	for(Book b:list) {
    		if(b.getYear() == year) {
    			res.add(b);
    		}
    	}
    	}
    	return res;
    }
}
