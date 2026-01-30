package Level1;

public class Password2 {
public static void main(String[] args) {
	String s="Iava1234";
	if(s.length() < 8) {
		System.out.println("Invalid");
		return;
	}
	boolean upper=false;
	boolean digit=false;
	for(char c:s.toCharArray()) {
		if(Character.isDigit(c) ) {
			digit=true;
		}
		if(Character.isUpperCase(c)) {
		upper=true;
	}
	} 
	if(upper && digit) {
	System.out.println("Valid");
	return;
	}
	System.out.println("Invalid");
	
}
}
