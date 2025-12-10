package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to print 0 to 100 prime numbers ..? 
public class TestLPDemo15 {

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
		System.out.println("Enter a number up to where you need prime numbers");
		int num = sc.nextInt();

		for (int i = 0; i <= num; i++) {
			if (isPrime(i)) {
				System.out.print(i + " ");
			}
		}

	}

}
