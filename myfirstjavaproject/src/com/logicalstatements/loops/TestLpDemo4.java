package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to find factors of a given number ..?
//input = 6 
//ouput = 1 2 3 =6 

//input = 9 
//output = 1 3 9

//input = 24 
//output = 1 2 3 4 6 8 12 24

//input = 28 
//output = 1 2 4 7 14 =28 

public class TestLpDemo4 {

	static void findFactors(int n) {

		for (int i = 1; i <= n/2; i++) {
			if (n % i == 0) {
				System.out.print(i + " ");
			}
		}
		System.out.println(n);
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find factors : ");
		int num = sc.nextInt();

		// Calling a method by value
		findFactors(num);
	}

}
