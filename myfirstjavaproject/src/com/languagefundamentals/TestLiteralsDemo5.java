package com.languagefundamentals;

public class TestLiteralsDemo5 {

	public static void main(String[] args) {

		boolean flag = false;
		int age = 16;

		if (age >= 18) {
			flag = true;
		}

		if (flag) {
			System.out.println("You are Eligible for Driving or voting !");
		} else {
			System.out.println("You are not Eligible for Driving or voting !");
		}

	}

}
