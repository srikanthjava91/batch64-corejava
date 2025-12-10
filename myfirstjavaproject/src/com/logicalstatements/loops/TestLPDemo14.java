package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to print sum of the digits of a given number..? 
//input : 456 
//output : 15 

//input : 345
//output : 12 

//input  : 9 
//output : 9

//input  : 123456
//output : 21
public class TestLPDemo14 {

	// 123
	static int sumOfDigits(int n) {
		int sum = 0;
		int r = 0;

		while (n != 0) {
			r = n % 10;// 3 2 1
			n = n / 10;// 12 1 0
			sum = sum + r;
		}
		return sum;
	}

	public static void main(String[] args) {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		int sum = sumOfDigits(num);

		System.out.println("SUm of the digits of a given numbers : " + sum);
	}

}
