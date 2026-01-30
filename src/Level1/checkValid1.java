package Level1;
import java.util.*;
public class checkValid1 {
public static void main(String[] args) {
//	String s="Amit Bargav";
//	if(!s.matches("[a-zA-Z ]+")) {
//		System.out.println("Invalid");
//		return;
//	}
//	StringBuilder sb=new StringBuilder();
//	String[] words=s.trim().split("\\s+");
//	for(String word:words) {
//		sb.append(word.charAt(0));
//	}
//	System.out.println(sb.toString().toUpperCase());
	
	
	//2nd APPROACH
	
	String s="samit mehta";
	for(char c:s.toCharArray()) {
		if(!Character.isLetter(c)  && c!=' ') {
			System.out.println("Invalid");
			return;
		}
	}
	String[] words=s.trim().split("\\s+");
	StringBuilder sb=new StringBuilder();
	for(String w:words) {
		sb.append(Character.toUpperCase(w.charAt(0)));
	}
	System.out.println(sb.toString());
}
}
