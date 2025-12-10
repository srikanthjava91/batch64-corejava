package com.oops;

class A {

	void method1() {

	}
}

class B extends A {
	void method1(int a) {

	}
}

public class TestMOLDemo4 {

	void main(String... args) {
		System.out.println("main method started !");
		addition("", 10);
		addition("", 10, 20);
		addition("", 10, 20, 30);
		addition("", 10, 20, 30, 40);
		addition("", 10, 20, 30, 40, 50);
		addition("", 10, 20, 30, 40, 50, 60);
		addition("", 10, 20, 30, 40, 50, 60, 70);
	}

	
	void addition(String a, int na) {
		System.out.println("normal method ");
	}
	// The variable argument type int of the method addition must be the last
	// parameter
	void addition(String a, int... numbers) {
		System.out.println("var args info ");
		int sum = 0;
		for (int n : numbers) {
			sum = sum + n;
		}
		System.out.println("sum of the elements : " + sum);
	}
}
