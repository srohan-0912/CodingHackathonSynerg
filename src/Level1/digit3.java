package Level1;

public class digit3 {
public static void main(String[] args) {
	int a=123456785;
	int tar=5;
	int temp=a;
	int cnt=0;
	while(temp>0) {
		cnt++;
		temp/=10;
	}
	
	temp=a;
	while(temp>0) {
		int rem=temp%10;
		if(rem == tar) {
			System.out.println("index Of 5 is "+ (cnt-1));
			return;
		}
	   temp/=10;
	   cnt--;
	 
	}
	System.out.println("Invalid");
	
}
}
