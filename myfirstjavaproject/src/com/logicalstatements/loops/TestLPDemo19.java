package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLPDemo19 {

	static boolean isArmStrong(int num) {
		boolean status = false;
		int r = 0;
		int sumP = 0;
		int temp = num;

		String strnum = Integer.toString(num);// 153
		int digitCount = strnum.length();// 4

		while (num != 0) {
			r = num % 10;
			num = num / 10;
			sumP = sumP + (int) Math.pow(r, digitCount);
		}

		if (sumP == temp) {
			status = true;
		}

		return status;
	}

	public static void main(String[] args) {

		System.out.println("main method started ");

//		System.out.println(Math.pow(2, 3));
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		boolean status = isArmStrong(num);

		if (status) {
			System.out.println("The Given number is Armstrong : ");
		} else {
			System.out.println("The Given number is not a Armstrong : ");
		}

	}

}
