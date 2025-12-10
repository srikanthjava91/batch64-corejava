package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to find factorial of a given number using Recursion.?
public class TestLPDemo7 {

	static long findfact(int n) {

		if (n == 0 || n == 1) {
			return 1;
		} else {
			return n * findfact(n - 1);
		}

	}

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
