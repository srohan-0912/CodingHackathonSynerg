//Q4. Password Validator 2.0
//Valid if:
//at least 1 uppercase
//at least 1 lowercase
//at least 1 digit
//at least 1 special char
//length ≥ 10
//Input: Abc@12345x
//Output: Valid 

package Pratice;

public class PasswordValidate {
public static void main(String[] args) {
	String s="Abc@12345x";
	System.out.println(check(s));
}
static String check(String s) {

    if (s.length() < 10) {
        return "Invalid";
    }

    boolean hasUpper = false;
    boolean hasLower = false;
    boolean hasDigit = false;
    boolean hasSpecial = false;

    for (int i = 0; i < s.length(); i++) {
        char ch = s.charAt(i);

        if (Character.isUpperCase(ch)) {
            hasUpper = true;
        } 
        else if (Character.isLowerCase(ch)) {
            hasLower = true;
        } 
        else if (Character.isDigit(ch)) {
            hasDigit = true;
        } 
        else {
            hasSpecial = true;
        }
    }

    if (hasUpper && hasLower && hasDigit && hasSpecial) {
        return "Valid";
    } else {
        return "Invalid";
    }
}
}