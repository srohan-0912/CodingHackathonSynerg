//Q5. Matrix Border Sum
//
//Sum only border elements of 4x4 matrix.
//
//Input:
//
//1 2 3 4
//5 6 7 8
//9 1 2 3
//4 5 6 7
//
//
//Output: 1+2+3+4+8+3+7+6+5+4+9+5 = 57

package Pratice;

public class SumBorder {
public static void main(String[] args) {
	int[][] matrix= {{1,2,3,4},{5,6,7,8},{9,1,2,3},{4,5,6,7}};
	int row=matrix.length-1;
	int col=matrix[0].length-1;
	
	int sum=0;
	for(int i=0;i<matrix.length;i++) {
		for(int j=0;j<matrix.length;j++) {
			if(i == 0 || i==row || j == 0 || j== col) {
				sum+=matrix[i][j];
			}
		}
	}
	System.out.println(sum);
}
}
