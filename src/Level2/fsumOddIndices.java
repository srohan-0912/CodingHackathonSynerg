//Problem 5:
//Sum the all the even digits that are present at odd indices.
//Input: 12345678
//Output: 20
//Explanation: 2 + 4 + 6 + 8 = 20
//Input: 12375678
//Output: 20
//Explanation: 2 + 6 + 8 = 16
//Input: 12355578
//Output: 10
//Explanation: 2 + 8 = 10


package Level2;

public class fsumOddIndices {
public static void main(String[] args) {
	int a=12355578;
	int temp=a;
	int len=0;
	while(temp!=0) {
		len++;
		temp/=10;
	}
	
	temp=a;
	int sum=0;
	while(temp!=0) {
		int rem=temp%10;
		len--;
		if(len%2 != 0 && rem%2 == 0) {
			sum+=rem;
		}
		temp/=10;
	}
	System.out.println(sum);;
	
}
}
