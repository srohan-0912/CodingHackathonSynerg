//Problem 2:
//Word Length Pattern Checker

//A sentence is valid if 
//1) Word lengths form a strictly increasing or decreasing sequence.
//2) No two adjacent words should have the same length.
//3) The sentence must contain at least 4 words to be evaluated.
//4) Words must consist only of alphabets (no numbers, special characters, or mixed words like 
//"go2", "hello!").
//5) The first and last word must have a difference in length ≥ 2.
//6) Input is case-insensitive; treat "Hello" and "hello" the same.

//Input: I am here today
//Output: Valid Sentence

//Input: Hi I am on Mars
//Output: Invalid Sentence
//Rule 1 not satisfied Word lengths: 2, 1, 2, 2, 4 → Mixed and not strictly increasing or 
//decreasing
//Rule 2 fails as the adjacent words “am” and “on” have same lengths

//Input: Go now fast
//Output: Invalid Sentence
//Rule 3 fails as the sentence has less than 4 words

//Input: Hello!
//Output: Invalid Sentence
//Rule 4 fails as it has special characters

//Input: We are here now
//Output: Invalid Sentence
//Violates rule 5 as the length difference between first word and last word is less than 2



package Level3;

public class bPatternChecker {
public static void main(String[] args) {
	System.out.println(check("I am here today"));   //Valid Sentence
	System.out.println(check("Hi I am on Mars"));  //Invalid Rule 1 not satisfied Word lengths: 2, 1, 2, 2, 4 → Mixed and not strictly increasing or decreasing
	                                               //Rule 2 fails as the adjacent words “am” and “on” have same lengths
	System.out.println(check("We are here now"));  ////Output: Invalid Sentence
	  // rule 5 as the length difference between first word and last word is less than 2
	System.out.println(check("Go now fast"));//Output: Invalid Sentence
	//Rule 3 fails as the sentence has less than 4 words
	
}
static String check(String s) {
	s=s.toLowerCase();
	String[] str=s.split(" ");
	
	//Rule 3 check length must be greater than 3 
	if(str.length < 4) {
		return "Invalid \nRule 3 fails length less than 3";
	}
	
	//Rule 4 check alphabet 
	for(String w:str) {
		for(int i=0;i<w.length();i++) {
			 if(!Character.isLetter(w.charAt(i))) {
		         return "Invalid\nRule 4 fails: word contains non-letter";
		   }
		}
	}
	
	//Rule 1 check increasing or decreasing 
	int[] len=new int[str.length];
	for(int i=0;i<str.length;i++) {
		len[i]=str[i].length();
	}
	boolean increasing = false;
	boolean decreasing = false;

	if (len[1] > len[0]) {
	    increasing = true;
	} else if (len[1] < len[0]) {
	    decreasing = true;
	} else {
	    // equal lengths → violates Rule 2 (adjacent words cannot have same length)
	    return "Invalid\nRule 2 fails: adjacent words have same length";
	}

	for (int i = 1; i < len.length; i++) {
	    if (increasing && len[i] <= len[i - 1]) {
	        return "Invalid\nRule 1 fails: not strictly increasing";
	    }
	    if (decreasing && len[i] >= len[i - 1]) {
	        return "Invalid\nRule 1 fails: not strictly decreasing";
	    }
	    //Rule 2
	    // Also check Rule 2 again (no equal adjacent lengths)
	    if (len[i] == len[i - 1]) {
	        return "Invalid\nRule 2 fails: adjacent words have same length";
	    }
	}
	//Rule 5  The first and last word must have a difference in length ≥ 2.
	if(Math.abs(len[0]-len[len.length-1]) < 2) {
		return "Invalid \nRule 5 fails length is less than 2";
	} 
	return "Valid";
}
}
