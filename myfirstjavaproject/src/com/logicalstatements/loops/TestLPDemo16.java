package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to check the given number is prime or not .? 
public class TestLPDemo16 {

	static boolean isPrime(int n) {
		boolean status = true;
		if (n == 0 || n == 1) {
			return false;
		}

		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				status = false;
				break;
			}
		}

		return status;
	}

	public static void main(String[] args) {

		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to check the given number is prime or not ");
		int num = sc.nextInt();

		boolean status = isPrime(num);

		if (status) {
			System.out.println("The given numer is prime !!");
		} else {
			System.out.println("The given numer is not a prime !!");
		}

	}

}
