package com.excepionhandling;

import java.util.Scanner;

public class TestExDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started !");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();

		System.out.println("Enter b number");
		int b = sc.nextInt();

		try {
			System.out.println(a / b);
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Good afternoon !!");
		System.out.println("Have a nice day !!");
		System.out.println("main method ended !");

	}
}
