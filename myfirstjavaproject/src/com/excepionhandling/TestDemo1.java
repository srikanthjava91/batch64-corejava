package com.excepionhandling;

import java.util.Scanner;

public class TestDemo1 {

	public static void main(String[] args) throws SuneelException {
		System.out.println("main method strated ");
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter a age : ");
		int age = sc.nextInt();

		if (age > 18) {
			System.out.println("You are eligible for Driving and Voting !");
		} else {
			throw new SuneelException("Babu chitti niku inka time undi ra !");
		}
		System.out.println("main method ended ");
	}
}
