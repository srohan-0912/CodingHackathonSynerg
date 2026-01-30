package Level1;

public class PalinE {
public static void main(String[] args) {
	String s="_331";
	char[] arr=s.toCharArray();
	boolean isValid=false;
	int blank=s.indexOf('_');
	for(char d=0;d<='9';d++) {
	 arr[blank]=d;
	 if(arr[0]== arr[3] && arr[1] == arr[2]) {
		 isValid=true;
		 break;	
	 }  
	}
	if(isValid) {
		System.out.println("Valid");
		return;
	}
	System.out.println("Not Valid");
}
}
