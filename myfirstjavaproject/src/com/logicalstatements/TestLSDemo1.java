package com.logicalstatements;

import java.util.Scanner;

public class TestLSDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age : ");
		int age = sc.nextInt();

		if (age >= 18) {
			System.out.println("You are eligible for Driving !!");
			System.out.println("You are eligible for Voting !!");

			System.out.println("Enter your Job status : ");
			boolean jobStatus = sc.nextBoolean();

			if (jobStatus == true) {

				System.out.println("You are eligible for Marriage !!");
			} else {
				System.out.println("Arey !! niku inka time undi ra ");
			}

		} else {
			System.out.println("You are not eligible for Driving or marriage or voting !");
			System.out.println("Arey !! niku inka time undi ra ");
		}

		System.out.println("main method Ended ");
	}
}
