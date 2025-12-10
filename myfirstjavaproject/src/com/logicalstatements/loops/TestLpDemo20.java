package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to Convert Decimal to Binary ..?

//input : 18 --> output --> 10010
//input : 45 --> output --> 101101 
public class TestLpDemo20 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		int n = sc.nextInt();// 18
		int r = 0;
		String binaryValue = "";
//		int[] arr = new int[50];
//		int i = 0;

		while (n != 0) {
			r = n % 2;// 18%2 -> 0, 9%2-> 1, 4%2-> 0, 2%2 -> 0, 1%2 -> 1
			n = n / 2;// 18/2 -> 9, 9/2 -> 4, 4/2 -> 2, 2/2 -> 1, 1/2 -> 0
			binaryValue = r + binaryValue;
//			arr[i] = r;
//			i++;
		}

//		for (int j = i - 1; j >= 0; j--) {
//			System.out.print(arr[j]);
//		}

		System.out.println("Binary value of a given number : " + binaryValue);
	}
}
