//Q2. Reverse only vowels
//
//Input: "education"
//Output: "oducatein"

package Pratice;

public class ReverseOnlyVowels {
public static void main(String[] args) {
	String s="education";
	
	char[] arr=s.toCharArray();
	int left=0;
	int right=arr.length-1;
	while(left<right) {
		while(left<right && !isVowel(arr[left])) {
			left++;
		}
        while (left < right && !isVowel(arr[right])) {
            right--;
        }
       
        //Swap
        char temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        left++;
        right--;
	}
	System.out.println(new String(arr));
}
static boolean isVowel(char c) {
	return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
}
}
