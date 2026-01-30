//Problem 6:
//You are designing a loan eligibility system. The rules are:
//• The borrower’s age must be between 25 and 60 years.
//• The borrower must have a minimum monthly income of Rs30000.
//• The borrower should not have any existing loans.
//Write a program to check if the borrower is eligible for a loan.
//Input:
//age: 30
//monthlyIncome: 35000
//existingLoans: false
//Output: Eligible for Loan
//Input: 
//age: 24 
//monthlyIncome: 40000 
//existingLoans: false
//Output: Not Eligible for Loan

package Level2;

import java.util.Scanner;

public class gLoanEligible {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int age=sc.nextInt();
	long monthlyInc=sc.nextLong();
	boolean  loan=sc.nextBoolean();
	
	System.out.println(eligible(age,monthlyInc,loan));
}
static String eligible(int age,long monthlyInc,boolean loan) {
	if(age<=25 || age>=60) {
		return "Not Eligible";
	}
	if(monthlyInc < 30000) {
		return "Not Eligible";
	}
	
	if(loan) {
		return "Not Eligible";
	}
	return "Eligible";
	
//
//    if (age >= 25 && age <= 60 &&
//        monthlyIncome >= 30000 &&
//        !existingLoans) {
//
//        return "Eligible for Loan";
//    }
//
//    return "Not Eligible for Loan";
}
}
