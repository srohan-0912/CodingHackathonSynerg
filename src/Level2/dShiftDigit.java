//Problem 4:
//Shift each digit forward by 1 (9 becomes 0).
//Input: 389
//Output: 490

package Level2;

public class dShiftDigit {
public static void main(String[] args) {
	String s1="389";
	System.out.println(check(s1));
	
	String s2="290";
	System.out.println(check(s2));
	
}
static String check(String s) {
    StringBuilder sb = new StringBuilder(s); // COPY s

    int i = sb.length() - 1;

    while (i >= 0 && sb.charAt(i) == '9') {
        sb.setCharAt(i, '0');
        i--;
    }

    if (i >= 0) {
        sb.setCharAt(i, (char)(sb.charAt(i) + 1));
    } else {
        sb.insert(0, '1');
    }

    return sb.toString();
}
}