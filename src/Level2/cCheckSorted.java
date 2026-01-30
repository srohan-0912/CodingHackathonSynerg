//Problem 3: 
//Check if digits are in ascending order also if there are two digits same and repeated can be still 
//considered sorted..
//Input: 123579
//Output: Sorted
//Input: 1233579 (sorted even if 3 is repeated twice)
//Output: Sorted 
//Input: 132579
//Output: Unsorted

package Level2;

import java.util.*;;

public class cCheckSorted {
public static void main(String[] args) {
	String s="123478";
	
	System.out.println(strsorted(s)); 
	System.out.println(strsorted("132579"));
	
	int a=123478;
	System.out.println(intSorted(a));
	System.out.println(intSorted(132579));
	
	
}
    static String strsorted(String s) {
	
	for(int i=0;i<s.length()-1;i++) {
		if(s.charAt(i) > s.charAt(i+1)) {
			return "Unsorted";
		}
	}
	return "sorted";
}
   static String intSorted(int a) {
	   
	 int prev=10;    //THE DIGIT ARE FROM 0-9 So we take 10
	 while(a!=0) {
		 int rem=a%10;
		 if(rem <= prev) {
			 prev=rem;
		 }
		 else {
			return "Unvalid";
		 }
		 a/=10;
	 }
	 
	return "valid";
	
	
}
}
