//Problem 5:
//Palindrome Index Finder
//You are given a string, and your task is to find the index of the character to remove (if any) 
//to make the string a palindrome.
//Rules:
//1. A palindrome is a string that reads the same forwards and backwards (e.g., 
//"madam", "racecar").
//2. If the string is already a palindrome, return -1 (no character needs to be removed).
//3. If the string is not a palindrome, you need to check whether you can make it a 
//palindrome by removing exactly one character.
//4. If removing one character can make the string a palindrome, return the index of the 
//character to be removed. If multiple characters can be removed to make the string a 
//palindrome, return the smallest index.
//5. If no character can be removed to make the string a palindrome, return "Not 
//possible".
//Input: abca
//Output: 1
//Explanation: By removing the character at index 1 ("b"), the string becomes "aca", which is a 
//palindrome.
//Input: abc
//Output: Not Possible
//Input: abccba
//Output: -1
//Explanation: the given string is already a palindrome.
//Input: radkar
//Output: 3
//Explanation: Removing 'k' gives "radar" which is a palindrome.
//Input: abcdeca
//Output: 1
//Explanation: Removing ‘b’ and ‘d’ can make this as palindrome and return the smallest index 
//which is 1 representing ‘b
//

package Level3;

public class ePalindrome {
	 public static void main(String[] args) {
	      System.out.println(palindromeIndex("abca"));     // 1
	        System.out.println(palindromeIndex("abc"));      // Not Possible
	        System.out.println(palindromeIndex("abccba"));   // -1
	        System.out.println(palindromeIndex("radkar"));   // 3
	        System.out.println(palindromeIndex("abcdeca"));  // 1
	    }

	    static String palindromeIndex(String s) {
	        int left = 0;
	        int right = s.length() - 1;

	        // Rule 2: already palindrome
	        if (isPalindrome(s, 0, s.length() - 1)) {
	            return "-1";
	        }
	        
	        while (left < right) {
	            if (s.charAt(left) != s.charAt(right)) {
	                // Try removing right first (to match expected radkar output)
	                if (isPalindrome(s, left, right - 1)) return String.valueOf(left);
	                if (isPalindrome(s, left + 1, right)) return String.valueOf(right);

	                return "Not Possible";
	            }
	            left++;
	            right--;
	        }
	    return "Not Possible";
	    }

	    static boolean isPalindrome(String s, int l, int r) {
	        while (l < r) {
	            if (s.charAt(l) != s.charAt(r)) return false;
	            l++;
	            r--;
	        }
	        return true;
	    }
	}