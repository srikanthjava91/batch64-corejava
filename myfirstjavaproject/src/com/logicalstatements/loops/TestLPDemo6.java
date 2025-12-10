package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to find factorial of a given number using for loop
//the product of a positive integer and all the integers below it; 
//e.g. factorial four (4!) is equal to 24.

// input is 4 
// output : 1*2*3*4 = 24 
public class TestLPDemo6 {

	static long findfact(int n) {
		long fact = 1;
		for (int i = 1; i <= n; i++) {
			fact = fact * i;
		}
		return fact;
	}

	// Driver method
	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();

		// call the method
		long factorial = findfact(num);

		System.out.println("Factorial of a given number is : " + factorial);
		sc.close();
		System.out.println("main method ended ");
	}

}
