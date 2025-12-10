package com.javaintro;

public class TestDemo8 {

	static int a = 10;
	static String name = "Vcube";

	//can we call instance methods in instance area ..? 
	void method3() {
//		method4();
		System.out.println("methdo3 called ");
	}

	void method4() {
		System.out.println("method4 called ");
	}

	public static void main(String[] args) {
		System.out.println("main method started !");

		// calling static method1 in main method
		method1();

	}

	// calling static method2 in method1
	static void method1() {
		method2();
		System.out.println("method1 called !");
	}

	//Can we call instance methods in static area ..? 
	static void method2() {
//		method3();
		System.out.println("method2 called ");
	}

}
