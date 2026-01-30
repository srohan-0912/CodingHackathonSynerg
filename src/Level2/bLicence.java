//Problem 2:
//License Plate Code Validator
//Format: "XX-NNNN" where X is a capital letter and N is a digit. And no two digits can be repeated 
//sequentially Validate.
//Input: KA-1234
//Output: Valid
//Input: KA-1224
//Output: In Valid (as digit 2 repeats sequentially.)
//Input: K1-1234
//Output: Invalid


package Level2;

public class bLicence {
public static void main(String[] args) {
	String s1="KA-1234";
	System.out.println(license(s1));   //Valid
	String s2="KA-1224";
	System.out.println(license(s2));   //Invalid
	
	String s3="K1-1234";
	System.out.println(license(s3));
	
}
static String license(String s) {
	 // 1️ Length check
    if (s.length() != 7) {
        return "Invalid";
    }
	
	if(!Character.isUpperCase(s.charAt(0)) || !Character.isUpperCase(s.charAt(1))) {
		return "Invalid";
	}
	if(s.charAt(2) != '-') {
		return "Invalid";
	}
    // Digits check
    for (int i = 3; i < s.length(); i++) {
        if (!Character.isDigit(s.charAt(i))) {
            return "Invalid";
        }
    }

    // No sequential repeated digits
    for (int i = 4; i < s.length(); i++) {
        if (s.charAt(i) == s.charAt(i - 1)) {
            return "Invalid";
        }
    }
	return "valid";
}
}
