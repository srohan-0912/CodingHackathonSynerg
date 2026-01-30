//LEVEL – 2
//Problem 1:
//Count frequency of each digit (0-9) in a long numeric string.
//Input: 122345567789
//Output:
//1: 1 
//2: 2 
//3: 1
//4: 1
//5: 2
//6: 1
//7: 2
//8: 1
//9: 1

package Level2;
import java.util.*;
public class aMap {
public static void main(String[] args) {
	String s="122345567789";
	        //USING HASHMAP
//	Map<Character,Integer> map=new HashMap<>();
//	for(char c:s.toCharArray()) {
//		map.put(c,map.getOrDefault(c, 0)+1);
//	}
//	for(Map.Entry<Character,Integer> e:map.entrySet()) {
//		System.out.println(e.getKey()+": "+e.getValue());
//	}
	
	       //WITHOUT HASHMAP
	int[] arr=new int[10];
	for(int i=0;i<s.length();i++) {
		arr[s.charAt(i) - '0']++;
	}
	for(int i=0;i<10;i++) {
		if(arr[i]>0) {
			System.out.println(i+": "+arr[i]);
		}
	}
}
}
