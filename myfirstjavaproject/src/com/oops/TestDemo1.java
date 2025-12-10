package com.oops;

public class TestDemo1 {

	int i;
	String name;

	TestDemo1() {
		System.out.println("no arg");
	}

	TestDemo1(int i, String name) {
		System.out.println("Parm args");
		this();
	}

	 void main() {
		System.out.println(" main method started from TestDemo1");
		TestDemo1 t1 = new TestDemo1(1, "Srikanth");
	}
}
