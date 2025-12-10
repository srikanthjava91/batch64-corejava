package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo2 {

	public static void main(String[] args) {

		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age : ");
		int age = sc.nextInt();// 22

		if (age >= 18)
			System.out.println("You are eligible for Driving !!");
		else {
			System.out.println("You are not eligible for Driving or marriage or voting !");
			System.out.println("Arey !! niku inka time undi ra ");
		}

		System.out.println("main method Ended ");

	}

}
