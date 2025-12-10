package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to print the reverse number &  given number is Palindrome or not ..? 
///reverse number
//input : 567
//output : 765

public class TestLPDemo17 {

	static int reverseNum(int n) {
		int rev = 0;
		int r = 0;
		int temp = n;

		while (n != 0) {
			r = n % 10;// 567%10-> 7, 56%10 -> 6, 5%10-> 5
			n = n / 10; // 567/10 --> 56,56/10-> 5, 5/10 -> 0
			rev = rev * 10 + r;// 7 76 765
		}

		return rev;
	}

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int rev = reverseNum(num);

		System.out.println("Reverse number of the given number : " + rev);

		if (num == rev) {
			System.out.println("the given number is palindrome ");
		} else {
			System.out.println("the given number is not a palindrome ");
		}
	}

}
