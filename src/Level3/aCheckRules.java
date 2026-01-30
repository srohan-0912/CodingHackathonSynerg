//LEVEL – 3
//Problem 1:
//A product serial code must meet these rules:
//1) It must start with 2 uppercase letters. These letters must not be consecutive (e.g., "AB" 
//is invalid, "AZ" is valid).
//2) Followed by 4 digits.
//3) The sum of these 4 digits must be an even number. It must not contain any 
//repeated digits.
//4) Ends with exactly one special character from this list: @, #, $, %, &.
//5) The special character must not be $ if the numeric portion contains a zero.
//6) The total length must be exactly 7 characters.

//Input: AZ1234@
//Output: Valid Product code 
//Input: AZ123@
//Output: Invalid Product Code
//Rule 2 is not satisfied.
//Input: AZ1235@
//Output: Invalid Product Code
//Rule 3 is not satisfied
//Input: AZ1123@
//Output: Invalid Product Code
//Rule 3 is not satisfied.. no repeat
//Input: AZ1234@#
//Output: Invalid Product Code
//Rule 4 is not satisfied- more than one symbol is used
//Input: AZ1203$
//Output: Invalid Product Code
//Rule 5 is not satisfied.. 0 is present and ended with $


package Level3;
import java.util.*;
public class aCheckRules {
public static void main(String[] args) {
	System.out.println(valid("AZ1234@"));   // Valid Product Code;
	System.out.println(valid("AZ123@"));    //Invalid rule No 2
	System.out.println(valid("AZ1234@#"));        //Invalid Rule no 4 
}
static String valid(String s) {
	
	//Rule No 1
	if(!Character.isUpperCase(s.charAt(0)) || !Character.isUpperCase(s.charAt(1)) || Math.abs(s.charAt(1) - s.charAt(0)) == 1) {
		return "Invalid \nRule 1 is not Statisfied";
	}
	//Rule No 2
	for(int i=2;i<=5;i++) {
		if(!Character.isDigit(s.charAt(i))) {
			return "Invalid \nRule 2 is Not Valid";
		}
	}
	//Rule No 3
	Set<Character> set=new HashSet<>();
	int sum=0;
	for(int i=2;i<=5;i++) {
		sum+=s.charAt(i)-'0';
		if(set.contains(s.charAt(i))) {
			return "Invalid \nRule 3 is Not Statisfied....no repeat";
		}
		set.add(s.charAt(i));
		}
	    if(sum%2 !=0 ) {
			return "Invalid \nRule 3 is not statisfied....Not even";
		}
	  
	//Rule No 4 check special symbol
	char last=s.charAt(6);
	if("@#$%&".indexOf(last) == -1) {
		return "Invalid \nRule 4 is not statisfied";
	}
	//Rule No 5 Check For 0 and $
	boolean found=false;
	for(int i=2;i<=5;i++) {
		if(s.charAt(i) == '0') {
			found=true;
		}
	}   
	if(found && s.charAt(6) == '$') {
		return "Invalid \nRule No 5 is Not Statisfied";
	} 
	
	//Rule 7 Check For Length
	    if(s.length() != 7) {
		return "Invalid \nRule 6 Length is not 7";
		}
	
	return "Valid Product Code";
}
}
