package com.logicalstatements.loops;

// WAP to find fibonacci series using recursion ?
import java.util.Scanner;

public class TestLPDemo10 {

	static int fibbo(int n) {
		if (n <= 1) {
			return n;
		}

		return (fibbo(n - 1) + fibbo(n - 2));

	}

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		int n = sc.nextInt();
//		0 1 1 2 3 
		System.out.println(fibbo(n));

		for (int i = 0; i <= n; i++) {
			System.out.print(fibbo(i) + " ");
		}
	}
}
