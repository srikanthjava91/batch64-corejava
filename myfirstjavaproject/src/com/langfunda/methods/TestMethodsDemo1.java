package com.langfunda.methods;

//WAP to calculate Addition, sub, mul, div, modulus with no arg + no return type.
public class TestMethodsDemo1 {
	// CE : Return type for the method is missing
	// even though, if we are not return anything,
//	we must need to give void for a method, otherwise will get CE.
	// instance method : no return type + no arguments
	void addition() {
		System.out.println("in addition + ");
		byte a = 50;
		byte b = 50;
		int add = a + b; // Type mismatch: cannot convert from int to byte
		System.out.println(add);
	}

	void division() {
		System.out.println("in division");
		int x = 10;
		int y = 5;
		System.out.println(x / y);// 10/5 --> 2

	}

//	97%8 --> 8)97(12 
//	             96
//	           -------------
//	             1
	void modulus() {
		System.out.println("in modulus %");
		int a = 10;
		int b = 5;
		System.out.println(a % b);
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		TestMethodsDemo1 t1 = new TestMethodsDemo1();

		// calling the instance method
		t1.addition(); // sum
		t1.subtraction();// diff
		t1.multiplication();// product
		t1.modulus();// reminder
		t1.division();// quotient

		System.out.println();

		System.out.println("main method ended !");
	}

	// instance method : no return type + no arguments
	void subtraction() {
		System.out.println("in subtraction -");
		double d = 90;
		double d1 = 55.8;

		System.out.println(d - d1);
	}

	// instance method : no return type + no arguments
	void multiplication() {
		System.out.println("in multiplication *");
		double d = 5.5678;
		double d1 = 3.14568;

		System.out.println(d * d1);
	}

}
