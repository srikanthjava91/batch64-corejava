package com.langfunda.methods;

import java.util.Scanner;
import java.util.ArrayList;

//no return type + with arguments.
public class TestMethodsDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started !!");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number1 : ");
		int n1 = sc.nextInt();

		System.out.println("Enter a number2 : ");
		float n2 = sc.nextFloat();

		System.out.println("Enter a number3 : ");
		double n3 = sc.nextDouble();

		// calling a static method
		addition();

		// call by value
		addition(n1, n2, n3);
	}

	static void addition() {
		System.out.println("in addition!");
	}

	static void addition(int a, float b, double c) {
		System.out.println("in addition with args");
		System.out.println(a + b + c);
	}

}
