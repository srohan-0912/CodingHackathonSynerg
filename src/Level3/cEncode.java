//PROBLEM 3
//A message is encoded with a pattern:
//1) Even index → move character 1 step forward
//2) Odd index → move character 1 step backward
//3) Encoding is case-sensitive. 'A' becomes 'B', 'a' becomes 'b'.
//4) If shifting 'z' forward → wrap to 'a'. If shifting 'a' backward → wrap to 'z'. Similarly for 'Z' and 
//'A'.

//Input: AbzZ
//Output: BaaY
//Explanation: 
//Indexes: 0:A, 1:b, 2:z, 3:Z
//• Index 0 → 'A' → 'B'
//• Index 1 → 'b' → 'a'
//• Index 2 → 'z' → 'a' (wraparound)
//• Index 3 → 'Z' → 'Y'
//Input: hello
//Output: idmkp
//Explanation: 
//Indexes: 0:h, 1:e, 2:l, 3:l, 4:o
//• 0 → 'h' → 'i'
//• 1 → 'e' → 'd'
//• 2 → 'l' → 'm'
//• 3 → 'l' → 'k'
//• 4 → 'o' → 'p'


package Level3;

public class cEncode {
public static void main(String[] args) {
	System.out.println(encode("AbzZ"));   //BaaY
	System.out.println(encode("hello"));  //idmkp
}
static String encode(String s) {
//	StringBuilder sb=new StringBuilder();
	String ans="";
	for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
		if(i%2 == 0) {
			if(c == 'Z') {
				c='A';
			}
			else if(c=='z'){
				c='a';
			}
			else {
				c=(char) (c+1);
			}
		}
		else {
			if(c=='A') {
				c='Z';
			}
			else if(c=='a') {
				c='z';
			}
			else {
				c=(char)(c-1);
			}
		}
		ans+=c;
	}
	return ans;
}
}
