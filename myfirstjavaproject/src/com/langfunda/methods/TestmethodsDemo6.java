package com.langfunda.methods;

public class TestmethodsDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started ");

		System.out.println("addition of two values: " + addition());
		double pro = multplication();
		System.out.println("Product of two numbers : " + pro);

		System.out.println("half of the product : " + pro / 2);

		System.out.println("main method ended ");
	}

	static double multplication() {
		double product = 0;
		product = 10 * 50;// 500
		return product;// 500
	}

	static int addition() {
		int sum = 0;
		sum = 10 + 20;
		return sum;
	}

	float subtraction() {
		float diff = 0;

		return diff;
	}

}
