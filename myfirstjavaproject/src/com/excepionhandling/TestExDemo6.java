package com.excepionhandling;

import java.util.Scanner;

public class TestExDemo6 {

	public static void main(String[] args) {
		System.out.println("main method strated !!");
		Scanner sc = new Scanner(System.in);

		while (true) {
			try {
				System.out.println("enter the num");
				int n = sc.nextInt();
				break;
			} catch (Exception e) {
				System.out.println("enter a valid input");
				sc.nextLine();
			}
		}

		/*
		 * try { Scanner sc = new Scanner(System.in);
		 * System.out.println("Enter a number "); int num = sc.nextInt();
		 * System.out.println("Number is : " + num); } catch (Exception e) {
		 * System.err.println(e.toString()); }
		 */

		System.out.println("main method ended !!");
	}
}
