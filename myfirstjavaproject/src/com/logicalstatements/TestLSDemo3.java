package com.logicalstatements;

import java.util.Scanner;

//WAP to print max value from given elements through console.
public class TestLSDemo3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		int a = sc.nextInt();

		System.out.println("Enter another number ");
		int b = sc.nextInt();

		if (a > b) {
			System.out.println("A value is max : " + a);
		} else {
			System.out.println("B value is Max : " + b);
		}

	}

}
