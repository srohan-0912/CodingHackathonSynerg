package College2AddUserName;

import java.util.*;

public class nameList {
  
	
	//1.List to StoreUser Name
	private List<String> user=new ArrayList<>();
	
	public void addUser(String name) {
		user.add(name);
	}
	public void display() {
		System.out.println("Current user "+user);
	}
	
	//Remove userName
	public void removeUser(String name) {
		user.remove(name);
	}
	
	 //Part 2:sort
	public List<String> sortUser(){
		Collections.sort(user);
        return user;
	}
	public List<String> unique(){
		Set<String> set=new HashSet<>(user);
		List<String> res=new ArrayList<>(set);
		Collections.reverse(res);
		return res;
		
	}
	
	
	public static void main(String[] args) {
		nameList list=new nameList();
		list.addUser("Roma");
	    list.addUser("sanjay");
	    list.addUser("sanjith");
	    list.addUser("Sanjay v");
	    list.addUser("sent");
	    
	    
	    //Display
	    list.display();
	    
	    //Remove userName
	    list.removeUser("sanjay");
	    list.display();
	    
	    //Part 2:sort
	   
	    System.out.println( "Sorted User: "+list.sortUser());
	    
	    // Part 3: Unique + Reverse
	    System.out.println("Unique user: "+list.unique());
	}
}
