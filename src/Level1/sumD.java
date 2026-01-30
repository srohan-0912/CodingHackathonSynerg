package Level1;

public class sumD {
public static void main(String[] args) {
	String s="ID123ABC45";
	int sum=0;
	int num=0;
	for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
//		if(Character.isDigit(c)) {
//			sum+=c-'0';
//		}
		if(c>='0' && c<='9') {
			num=num*10+ c-'0';
			sum+=c-'0';
		}
	}
	System.out.println(num+" "+ sum);
}
}
