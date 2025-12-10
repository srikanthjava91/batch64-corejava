package com.logicalstatements.loops;

import java.util.Scanner;

//Q) WAP to print the given number is Armstrong number or not ..? 
//An Armstrong number (also known as a Narcissistic number) is a number that is equal to the sum of its own digits each raised to the power of the number of digits. 

//For example, 
//0 is an Armstrong number because (0^1 = 0)
//1 is an Armstrong number because (1^1 = 1)
//153 is an Armstrong number because (1^3 + 5^3 + 3^3 = 153).
//370 is an Armstrong number because  (3^3 + 7^3 + 0^3 ) = 370 
//371 is an Armstrong number because  (3^3 + 7^3 + 1^3 ) = 371
public class TestLPDemo18 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		int r = 0;
		int sumP = 0;
		int temp = num;

		while (num != 0) {
			r = num % 10;// 153%10 -> 3, 15%10 -> 5, 1%10 -> 1
			num = num / 10;// 153/10 -> 15, 15/10 -> 1, 1/10 -> 0
			sumP = sumP + r * r * r;
		}

		if (sumP == temp) {
			System.out.println("The Given number is Armstrong !");
		} else {
			System.out.println("The Given number is not a Armstrong !");
		}

	}

}
