package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to print math table using for loop.?
//input : 9 and 20 
//output : 
//9 * 1 = 9
//9 * 2 = 18
//9 * 3 = 27
//-----------
//9 * 20 = 180 
public class TestLpDemo3 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number for math table");
		int num = sc.nextInt();// 9

		System.out.println("Up to where you want to print : ");
		int n = sc.nextInt();// 20

		for (int i = 1; i <= n; i++) {
			System.out.println(num + " * " + i + " = " + num * i);
		}

	}
}
