package com.logicalstatements.loops;

import java.util.Scanner;

//WAP to do fibonacci series.?
//0 1 1 2 3 5 8 13 21 34 
//input : 10 
//output : 0 1 1 2 3 5 8 13 21 34 
public class TestLPDemo9 {

	static void printFibonacci(int num) {
		int n1 = 0;
		int n2 = 1;
		int n3 = 0;
		System.out.print(n1 + " " + n2);
		
		for (int i = 1; i <= num-2; i++) {
			n3 = n1 + n2;
			System.out.print(" " + n3);
			n1 = n2;
			n2 = n3;
		}
	}

	public static void main(String[] args) {
		System.out.println("main method started !!");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number ");
		int num = sc.nextInt();
		printFibonacci(num);
		System.out.println();
		System.out.println("main method ended !");

	}

}
