package com.operators;

public class TestTernaryOperators {

	public static void main(String[] args) {

		int age = 18;
		String message = (age > 18) ? "You are eliguble for Driving " : "You are not eligible";
		System.out.println(message);

		String name1 = "Srikanth";
		String name2 = "Java";
		String maxStr = (name1.length() > name2.length()) ? name1 : name2;
		System.out.println(maxStr);

		int a = 10;
		int b = 20;
		int c = 30;
		int max = 0;
//		max = (a > b) ? a : b;

		max = (a > b) ? (b > c ? b : c) : (c > a ? c : a);

		System.out.println(max);

	}

}
