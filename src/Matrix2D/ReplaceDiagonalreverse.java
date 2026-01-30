//Write a java program to create a 4X4 array and get the values from using Scanner class. 
//Replace all backward diagonal elements of the matrix with -1.
//Eg:  if your input is,
//               2  4  9  0
//               7  2  1  1
//               1  5  8  3
//               6  8  0  9
//The output should be,
//               2   4   9  -1
//               7   2  -1   1
//               1  -1   8   3
//              -1   8   0   9

package Matrix2D;
import java.util.*;
public class ReplaceDiagonalreverse {
public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
     int[][] arr = new int[4][4];

     System.out.println("Enter 16 numbers:");

     // Input
     for (int i = 0; i < 4; i++) {
         for (int j = 0; j < 4; j++) {
             arr[i][j] = sc.nextInt();
         }
     }
   int n=4;
   for(int i=0;i<n;i++) {
	   arr[i][n-1-i]=-1;
   }
   // Output
   System.out.println("Resultant matrix:");
   for (int i = 0; i < n; i++) {
       for (int j = 0; j < n; j++) {
           System.out.print(arr[i][j] + " ");
       }
       System.out.println();
   }

   sc.close();
}
}
