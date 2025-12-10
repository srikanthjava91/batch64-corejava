package com.logicalstatements.loops;

import java.util.Scanner;

public class TestLPDemo18a {

	static boolean isArmStrong(int num) {
		boolean status = false;

		int r = 0;
		int sumP = 0;
		int temp = num;

		while (num != 0) {
			r = num % 10;// 153%10 -> 3, 15%10 -> 5, 1%10 -> 1
			num = num / 10;// 153/10 -> 15, 15/10 -> 1, 1/10 -> 0
			sumP = sumP + r * r * r;
		}

		if (sumP == temp) {
			status = true;
		}

		return status;
	}

	public static void main(String[] args) {

		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		boolean flag = isArmStrong(num);

		if (flag) {
			System.out.println("Given number is Armstrong ");
		} else {
			System.out.println("Given number is not armstorng ");
		}

	}

}
