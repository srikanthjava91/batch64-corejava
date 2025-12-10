package com.operators;

import java.util.Scanner;

//Arithmetic Operators : + - * / % 
public class TestArithmeticOpDemo1 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a1 number  :");
		int a1 = sc.nextInt();// 99

		System.out.println("Enter a2 number  :");
		int a2 = sc.nextInt();// 8

		// BODMAS
		System.out.println("Addition : " + a1 + a2);// 1020 --> String + other content will be String
		System.out.println("Addition : " + (a1 + a2));// 30
		// The operator - is undefined for the argument type(s) String, int
//		System.out.println("Subtraction " + a1-a2);//
		System.out.println("Subtraction " + (a1 - a2));//
		System.out.println("Multiplication : " + a1 * a2);// 200
		System.out.println("Division : " + a1 / a2);// quotient -> 12
		System.out.println("Modulus : " + a1 % a2);// reminder -> 3

	}
}
