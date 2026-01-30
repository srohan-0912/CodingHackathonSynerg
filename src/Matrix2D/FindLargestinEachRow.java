package Matrix2D;

import java.util.Scanner;

public class FindLargestinEachRow {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int row =sc.nextInt();
	int col=sc.nextInt();
	
	int[][] matrix=new int[row][col];
	for(int i=0;i<row;i++) {
		for(int j=0;j<col;j++) {
			matrix[i][j]=sc.nextInt();
		}
	}
	
	for(int i=0;i<matrix.length;i++) {
		int max=Integer.MIN_VALUE;
		for(int j=0;j<matrix[0].length;j++) {
			if(max<matrix[i][j]) {
				max=matrix[i][j];
			}
		}
		System.out.println("the largest number in row"+(i+1) +"is "+ max);
	}
}
}
