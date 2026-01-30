//Q6. Rotate Array by K
//
//Input:
//
//Array: 1 2 3 4 5
//K = 2
//
//
//Output:
//
//4 5 1 2 3


package Pratice;

import java.util.Arrays;

public class rotateArray {
public static void main(String[] args) {
	int[] arr= {1,2,3,4,5};
	int k=3;
	while(k>0) {
		rotate(arr  );
		k--;
	}
	System.out.println(Arrays.toString(arr));
}
static int[] rotate(int[] arr) {
	int left=0;
	int right=arr.length-1;
	while(left<right) {
		int  temp=arr[left];
		arr[left]=arr[right];
		arr[right]=temp;
		left++;
		right--;
	}
	return arr;
}
}
