package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to find the Given number is perfect or not ..?  
//perfect number means : "Sum of factors is equals to the given number" 
//is called perfect which exclude the the given number.

//input : 6 = 1 2 3 = 6 --> 6 
//output : true --> The given number is perfect

//input : 9 = 1 3 = 4 --> 9 false 
//output : false --> The given number is not perfect

//input : 28 =  1 2 4 7 14 = 28
//output : true --> The given number is perfect

public class TestLpDemo5 {

	static boolean isPerfect(int n) {
		boolean status = false;

		int sum = 0;

		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				sum = sum + i;
			}
		}

		if (sum == n) {
			status = true;
		}

		return status;
	}

	public static void main(String[] args) {
		System.out.println("main method started !");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number to find factors : ");
		int num = sc.nextInt();

		boolean flag = isPerfect(num);

		if (flag) {
			System.out.println("the Given number is perfect : ");
		} else {
			System.out.println("the Given number is not perfect : ");
		}
	}

}
